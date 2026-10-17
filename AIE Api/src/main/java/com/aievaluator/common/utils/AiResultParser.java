package com.aievaluator.common.utils;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.stereotype.Component;

import com.aievaluator.modal.CriteriaScore;
import com.aievaluator.modal.EvaluationResult;
import com.aievaluator.modal.RubricItem;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Utility class for parsing and extracting results from an AI-generated evaluation response.
 * <p>
 * This class provides methods to parse the JSON response, extract evaluation results,
 * and map them into domain-specific objects such as {@link EvaluationResult} and 
 * {@link CriteriaScore}.
 * </p>
 */
@Component
public class AiResultParser {

    private static final ObjectMapper mapper = new ObjectMapper();


    private static final Pattern JSON_OBJECT_PATTERN = Pattern.compile("\\{.*}", Pattern.DOTALL);
    
    
    /**
     * Parses the AI response to extract the first valid JSON block, even if there is noise around it.
     * 
     * @param aiResponse the raw response from the AI model
     * @return a {@link JsonNode} representing the parsed JSON data
     * @throws IOException if no valid JSON is found in the response
     */
    public JsonNode parseJson(String aiResponse) throws IOException {
        Matcher matcher = JSON_OBJECT_PATTERN.matcher(aiResponse);
        if (matcher.find()) {
            return mapper.readTree(matcher.group());
        } else {
            throw new IOException("No valid JSON found in AI response");
        }
    }
    
    
    /**
     * Extracts the evaluation result, including total score and feedback, from the parsed JSON.
     * 
     * @param root the root {@link JsonNode} representing the parsed JSON response
     * @param empId the ID of the employee being evaluated
     * @param taskId the ID of the task being evaluated
     * @return an {@link EvaluationResult} object containing the extracted result data
     */
    public EvaluationResult extractResult(JsonNode root, Long empId, Long taskId) {
        EvaluationResult result = new EvaluationResult();
        result.setFkEmpId(empId);
        result.setFkTaskId(taskId);
        result.setSubmitedAt(LocalDateTime.now());
        result.setTotalScore(root.get("Total").asLong());
        result.setAiFeedback(root.get("FinalFeedback").asText());
        return result;
    }
    
    
    /**
     * Extracts the individual criteria scores from the parsed JSON response.
     * 
     * @param root the root {@link JsonNode} representing the parsed JSON response
     * @param resultId the ID of the evaluation result for which the scores are being extracted
     * @return a list of {@link CriteriaScore} objects containing the extracted scores and comments
     */
    public List<CriteriaScore> extractScores(JsonNode root, long resultId, List<RubricItem> rubricItems) {
        List<CriteriaScore> scores = new ArrayList<>();

        root.fields().forEachRemaining(field -> {
            String key = field.getKey();
            if (!"Total".equals(key) && !"FinalFeedback".equals(key)) {
                JsonNode item = field.getValue();
                CriteriaScore score = new CriteriaScore();
                score.setFkResultId(resultId);
                score.setCriteriaName(key);
                score.setScore(item.get("score").asLong());
                
                // Get max score from rubricItems, default to 10
                Long maxScore = rubricItems.stream()
                    .filter(r -> r.getCriteriaName().equalsIgnoreCase(key))
                    .map(RubricItem::getMaxScore)
                    .findFirst()
                    .orElse(10L);  // default value if not found

                score.setMaxScore(maxScore);
                
                score.setComment(item.get("comment").asText());
                scores.add(score);
            }
        });

        return scores;
    }
}
