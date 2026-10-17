package com.aievaluator.evaluationresult.service;

import com.aievaluator.domain.EvaluationResultDto;
import com.aievaluator.domain.EvaluationWithCriteriaDto;
import com.aievaluator.domain.TaskEvaluationOverviewDTO;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface EvaluationResultService {
	
	Flux<EvaluationResultDto> getAllEvaluationsOfEmployeeByEmpId(Long empId);
	
	 Mono<EvaluationWithCriteriaDto> getEvaluationWithCriteria(long id);
	 
	 Flux<TaskEvaluationOverviewDTO> getTaskEvaluationByTaskId(long taskId);
}
