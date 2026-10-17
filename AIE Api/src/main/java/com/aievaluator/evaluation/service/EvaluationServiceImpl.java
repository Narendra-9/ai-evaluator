package com.aievaluator.evaluation.service;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import org.springframework.http.codec.multipart.FilePart;
import org.springframework.stereotype.Service;

import com.aievaluator.common.utils.AiFinalPromptBuilder;
import com.aievaluator.common.utils.AiResultParser;
import com.aievaluator.common.utils.OpenAiService;
import com.aievaluator.criteriascore.dao.CriteriaScoreRepository;
import com.aievaluator.evaluationresult.dao.EvaluationResultRepository;
import com.aievaluator.modal.CriteriaScore;
import com.aievaluator.modal.EvaluationResult;
import com.aievaluator.modal.RubricItem;
import com.aievaluator.rubricitem.dao.RubricItemRepository;
import com.aievaluator.taskdefinition.dao.TaskDefinitionRepository;
import com.fasterxml.jackson.databind.JsonNode;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;


/**
 * Implementation of the {@link EvaluationService} interface that handles the evaluation of uploaded files.
 * <p>
 * This service processes a ZIP file, extracts its contents, summarizes the files, and evaluates them based on a rubric.
 * It communicates with the OpenAI service to generate summaries and evaluation results and stores them in the database.
 * </p>
 */
@Service
@RequiredArgsConstructor
public class EvaluationServiceImpl implements EvaluationService {

	private static final int CHUNK_SIZE = 2000;
	private static final int MAX_TOKENS_SUMMARY = 300;
	private static final int MAX_TOKENS_FINAL = 700;

	private final OpenAiService openAiService;

	private final AiFinalPromptBuilder promptBuilder;

	private final RubricItemRepository rubricItemRepository;

	private final TaskDefinitionRepository taskDefinitionRepository;
	
	private final AiResultParser aiResultParser;
	
	private final EvaluationResultRepository evaluationResultRepository;
	
	private final CriteriaScoreRepository criteriaScoreRepository;

	
    /**
     * Evaluates an uploaded ZIP file, processes its content, and evaluates it according to a task's rubric.
     * <p>
     * This method extracts the contents of the uploaded ZIP file, summarizes the files based on their content, 
     * and evaluates the file summaries according to a rubric. The result is then stored in the database.
     * </p>
     * 
     * @param filePart the uploaded file part containing the ZIP file
     * @param empId    the employee ID for the evaluation context
     * @param taskId   the task ID for which the evaluation is being performed
     * @return a {@link Mono} containing the result of the evaluation as a string
     * @throws IOException if there is an error during file processing
     */
	@Override
	public Mono<String> evaluateUploadedZipFile(FilePart filePart,Long empId, Long taskId) throws IOException {
		Path tempDir = Files.createTempDirectory("unzipped");
		Path zipPath = tempDir.resolve(filePart.filename());

		return filePart.transferTo(zipPath).then(Mono.fromCallable(() -> unzipToMap(zipPath, tempDir)))
				.subscribeOn(Schedulers.boundedElastic()).flatMap(
						fileMap -> taskDefinitionRepository.findById(taskId)
								.flatMap(task -> summarizeFiles(fileMap, task.getDescription())
										.flatMap(summaries -> rubricItemRepository.findByFkTaskId(taskId).collectList()
												.flatMap(rubricItems -> evaluateWithRubric(rubricItems,
														task.getDescription(), task.getReferenceSummary(),
														summaries,empId,taskId)))))
				.doFinally(signal -> {
		            try {
		                Files.walk(tempDir)
		                    .sorted(Comparator.reverseOrder())
		                    .map(Path::toFile)
		                    .forEach(File::delete);
		            } catch (IOException e) {
		                e.printStackTrace();
		            }
		        });

	}

	
    /**
     * Splits the given code into smaller chunks to be processed.
     * <p>
     * This method is useful for breaking down large code files into smaller pieces to be summarized by an AI service.
     * </p>
     * 
     * @param code the code to be chunked
     * @return a list of chunks (strings)
     */
	private List<String> chunkCode(String code) {
		List<String> chunks = new ArrayList<>();
		for (int i = 0; i < code.length(); i += CHUNK_SIZE) {
			int end = Math.min(code.length(), i + CHUNK_SIZE);
			chunks.add(code.substring(i, end));
		}
		return chunks;
	}
	
	
    /**
     * Summarizes the content of the uploaded files.
     * <p>
     * This method communicates with the OpenAI service to generate a summary for each file chunk.
     * </p>
     * 
     * @param fileContents the content of the files to be summarized
     * @param taskDescription the task description to be included in the summary
     * @return a {@link Mono} containing a map of file names to their respective summaries
     */
	private Mono<Map<String, String>> summarizeFiles(Map<String, String> fileContents, String taskDescription) {
		List<Mono<Map.Entry<String, String>>> calls = new ArrayList<>();

		for (Map.Entry<String, String> entry : fileContents.entrySet()) {
			String fileName = entry.getKey();
			List<String> chunks = chunkCode(entry.getValue());

			for (int i = 0; i < chunks.size(); i++) {
				String prompt = "This file is part of the task: \"" + taskDescription + "\"\n" + "File: " + fileName
						+ " - Part " + (i + 1) + "\n" + "Summarize what this chunk contributes. Do not score.\n\n"
						+ chunks.get(i);

				int index = i;
				calls.add(openAiService.ask(prompt, "gpt-3.5-turbo", MAX_TOKENS_SUMMARY)
						.map(summary -> Map.entry(fileName + "#Part" + (index + 1), summary)));
			}
		}

		return Flux.merge(calls).collectMap(Map.Entry::getKey, Map.Entry::getValue, LinkedHashMap::new);
	}
	
	
    /**
     * Evaluates the files based on the provided rubric and task description.
     * <p>
     * This method generates the final evaluation result using the OpenAI service and saves the result to the database.
     * </p>
     * 
     * @param rubricItems the list of rubric items to evaluate against
     * @param taskDescription the task description for evaluation context
     * @param referenceSummary the reference summary for evaluation comparison
     * @param fileSummaries the summaries of the uploaded files
     * @param empId the employee ID for the evaluation context
     * @param taskId the task ID for which the evaluation is being performed
     * @return a {@link Mono} containing the result of the evaluation as a string
     */
	public Mono<String> evaluateWithRubric(List<RubricItem> rubricItems, String taskDescription,
			String referenceSummary, Map<String, String> fileSummaries, Long empId, Long taskId) {

		String finalPrompt = promptBuilder.buildPrompt(taskDescription, rubricItems, referenceSummary, fileSummaries);

		return openAiService.ask(finalPrompt, "gpt-4", MAX_TOKENS_FINAL)
		        .flatMap(aiJson -> {
		            try {
		                JsonNode root = aiResultParser.parseJson(aiJson);
		                EvaluationResult result = aiResultParser.extractResult(root, empId, taskId);
		                return evaluationResultRepository.save(result)
		                    .flatMap(savedResult -> {
		                        List<CriteriaScore> scores = aiResultParser.extractScores(root, savedResult.getId(),rubricItems);
		                        return criteriaScoreRepository.saveAll(scores).collectList().thenReturn(aiJson);
		                    });
		            } catch (IOException e) {
		                return Mono.error(new RuntimeException("Failed to parse AI JSON", e));
		            }
		        });
	}
	
    /**
     * Unzips the uploaded ZIP file and extracts its contents into a map of file names to file contents.
     * <p>
     * This method processes the ZIP file, extracting only code files (e.g., Java, JavaScript, Python) and storing their 
     * content in a map for further processing.
     * </p>
     * 
     * @param zipPath the path to the uploaded ZIP file
     * @param outputDir the directory where the extracted files should be placed
     * @return a map containing the file names and their respective contents
     * @throws IOException if an error occurs during file extraction
     */
	private Map<String, String> unzipToMap(Path zipPath, Path outputDir) throws IOException {
		Map<String, String> fileContentMap = new LinkedHashMap<>();

		try (ZipInputStream zis = new ZipInputStream(new FileInputStream(zipPath.toFile()))) {
			ZipEntry entry;
			while ((entry = zis.getNextEntry()) != null) {
				if (entry.isDirectory())
					continue;

				Path outFile = outputDir.resolve(entry.getName());
				Files.createDirectories(outFile.getParent());

				try (OutputStream os = Files.newOutputStream(outFile)) {
					zis.transferTo(os);
				}

				if (outFile.toString().endsWith(".java") || outFile.toString().endsWith(".js")
						|| outFile.toString().endsWith(".jsx") || outFile.toString().endsWith(".sql")|| outFile.toString().endsWith(".py")) {
					String content = Files.readString(outFile);
					fileContentMap.put(entry.getName(), content);
				}
			}
		}
		return fileContentMap;
	}

}
