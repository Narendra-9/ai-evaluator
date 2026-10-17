package com.aievaluator.evaluation.resource;

import java.io.IOException;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.codec.multipart.FilePart;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;

import com.aievaluator.evaluation.service.EvaluationService;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;


/**
 * REST controller for handling evaluation-related requests.
 * <p>
 * This controller provides an endpoint for uploading a ZIP file and evaluating its content.
 * The uploaded file is processed by the {@link EvaluationService} to perform further operations
 * related to the evaluation, such as extracting data from the file and performing task-related evaluations.
 * </p>
 */
@RestController
@RequestMapping("/api/evaluate")
@RequiredArgsConstructor
public class EvaluationResource {
	
	private final EvaluationService evaluationService;
	
	
    /**
     * Handles the upload of a ZIP file and evaluates its contents based on the provided task and employee IDs.
     * <p>
     * This method accepts a multipart file upload, extracts and processes the file, and then evaluates the 
     * data according to the specified task and employee IDs. If successful, it returns an HTTP 200 response with 
     * the evaluation result. If there is an error during the process, it returns an HTTP 500 response with an error message.
     * </p>
     * 
     * @param file   the ZIP file to be uploaded and evaluated
     * @param taskId the task ID to associate with the evaluation
     * @param empId  the employee ID for the evaluation context
     * @return a {@link Mono} containing a {@link ResponseEntity} with either the evaluation result or an error message
     *         wrapped in the response body
     */
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Mono<ResponseEntity<String>> evaluateZip(
    		 @RequestPart("file") FilePart file,
    		 @RequestParam Long taskId,
    		 @RequestParam Long empId) {
        try {
            return evaluationService.evaluateUploadedZipFile(file,empId, taskId)
                .map(ResponseEntity::ok);
        } catch (IOException e) {
            return Mono.just(ResponseEntity.status(500).body("Error handling ZIP file: " + e.getMessage()));
        }
    }
}
