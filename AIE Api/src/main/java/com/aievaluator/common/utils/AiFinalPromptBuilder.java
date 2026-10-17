package com.aievaluator.common.utils;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

import com.aievaluator.modal.RubricItem;

/**
 * Utility class responsible for building a prompt for AI evaluation based on a task description,
 * an evaluation rubric, reference summary, and summaries of submitted files.
 * <p>
 * This class constructs a prompt that is formatted in a way to instruct an AI to evaluate code
 * against a set of criteria, and return a final feedback summary along with scores in JSON format.
 * </p>
 * 
 * @see RubricItem
 */
@Component
public class AiFinalPromptBuilder {

    /**
     * Builds the evaluation prompt based on the provided task description, rubric items, reference
     * summary, and summaries of submitted files. The generated prompt is structured to guide the AI
     * in providing an evaluation summary and scores in a specific JSON format.
     * 
     * @param taskDescription a detailed description of the task being evaluated
     * @param rubricItems a list of rubric items that define the evaluation criteria
     * @param referenceSummary a reference summary outlining the ideal expected behavior (can be null or blank)
     * @param summaries a map of file names and their corresponding summaries to be evaluated
     * @return a string containing the formatted prompt for AI evaluation in JSON format
     */
	public String buildPrompt(String taskDescription, List<RubricItem> rubricItems, String referenceSummary,
			Map<String, String> summaries) {

		StringBuilder prompt = new StringBuilder();

		prompt.append("Task Description:\n").append(taskDescription).append("\n\n");

		if (referenceSummary != null && !referenceSummary.isBlank()) {
			prompt.append("Reference Summary (Ideal Expected Behavior):\n");
			prompt.append(referenceSummary).append("\n\n");
		}

		prompt.append("Evaluation Rubric:\n");
		for (RubricItem item : rubricItems) {
			prompt.append("- ").append(item.getCriteriaName()).append(" (max ").append(item.getMaxScore())
					.append("): ").append(item.getDescription()).append("\n");
		}

		prompt.append("\nSummaries of Submitted Files:\n");
		summaries.forEach((file, summary) -> 
			prompt.append("\n---\nFile: ").append(file).append("\n").append(summary)
		);

		prompt.append("\n\nInstructions:\n");
		prompt.append("Evaluate the code based on the rubric.\n");
		prompt.append("Before scoring anything, verify whether the submitted code matches the task described above.\n");
		prompt.append("Provide a final feedback summary. \n");
		prompt.append("If the submission does not solve the described task (e.g., implements an unrelated project), assign a score of 0 to all criteria and clearly mention the mismatch in the FinalFeedback.\n");
		prompt.append("Only evaluate and assign scores to criteria that are directly aligned with the described task.\n");
		prompt.append("Return ONLY valid JSON in the following format:\n\n");
		

		prompt.append("{\n");
		for (RubricItem item : rubricItems) {
		    prompt.append("  \"").append(item.getCriteriaName()).append("\": {\n")
		          .append("    \"score\": <integer from 0 to ").append(item.getMaxScore()).append(">,\n")
		          .append("    \"comment\": \"...\"\n")
		          .append("  },\n");
		}
		prompt.append("  \"Total\": <integer>,\n");
		prompt.append("  \"FinalFeedback\": \"short summary of overall evaluation\"\n");
		prompt.append("}\n\n");

		prompt.append("Output strictly in the above JSON format. Do not add any explanations or extra text.");


		return prompt.toString();
	}

}
