package com.aievaluator.evaluationresult.resource;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aievaluator.domain.EvaluationResultDto;
import com.aievaluator.domain.EvaluationWithCriteriaDto;
import com.aievaluator.domain.TaskEvaluationOverviewDTO;
import com.aievaluator.evaluationresult.service.EvaluationResultService;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


/**
 * REST controller for handling evaluation result related endpoints.
 * Provides methods to retrieve evaluation results for employees and tasks.
 */
@RestController
@RequestMapping("/api/evaluations")
@RequiredArgsConstructor
public class EvaluationResultResource {
	
    private final EvaluationResultService evaluationResultService;

    /**
     * Retrieves all evaluations for an employee by their employee ID.
     * 
     * @param empId the ID of the employee whose evaluations are to be retrieved.
     * @return a {@link Flux} containing {@link EvaluationResultDto} for the specified employee.
     */
    @GetMapping("/employee/{empId}")
    public Flux<EvaluationResultDto> getAllEvaluationsOfEmployeeByEmpId(@PathVariable Long empId) {
        return evaluationResultService.getAllEvaluationsOfEmployeeByEmpId(empId);
    }

    /**
     * Retrieves a specific evaluation by ID, along with its associated criteria.
     * 
     * @param id the ID of the evaluation to be retrieved.
     * @return a {@link Mono} containing the {@link EvaluationWithCriteriaDto} for the specified evaluation.
     */
    @GetMapping("/{id}/withCriteria")
    public Mono<EvaluationWithCriteriaDto> getEvaluationWithCriteria(@PathVariable long id) {
        return evaluationResultService.getEvaluationWithCriteria(id);
    }
    
    /**
     * Retrieves all task evaluations by task ID.
     * 
     * @param taskId the ID of the task whose evaluations are to be retrieved.
     * @return a {@link Flux} containing {@link TaskEvaluationOverviewDTO} for the specified task.
     */
    @GetMapping("/task/{taskId}")
    public Flux<TaskEvaluationOverviewDTO> getTaskEvaluations(@PathVariable long taskId) {
        return evaluationResultService.getTaskEvaluationByTaskId(taskId);
    }
}
