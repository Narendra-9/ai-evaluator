package com.aievaluator.evaluationresult.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.aievaluator.common.commonmapper.CommonMapper;
import com.aievaluator.criteriascore.dao.CriteriaScoreRepository;
import com.aievaluator.domain.EvaluationResultDto;
import com.aievaluator.domain.EvaluationWithCriteriaDto;
import com.aievaluator.domain.TaskEvaluationOverviewDTO;
import com.aievaluator.evaluationresult.dao.EvaluationResultRepository;
import com.aievaluator.modal.CriteriaScore;
import com.aievaluator.modal.TaskDefinition;
import com.aievaluator.taskdefinition.dao.TaskDefinitionRepository;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class EvaluationResultServiceImpl implements EvaluationResultService{
	
	private final EvaluationResultRepository evaluationResultRepository;
	
	private final CriteriaScoreRepository criteriaScoreRepository;
	
	private final EvaluationResultCustomRepository evaluationResultCustomRepository;
	
	private final TaskDefinitionRepository taskDefinitionRepository;
	
	private final CommonMapper commonMapper;

	@Override
	public Flux<EvaluationResultDto> getAllEvaluationsOfEmployeeByEmpId(Long empId) {
		return evaluationResultCustomRepository.findEvaluationsWithTaskDetailsByEmpId(empId);
	}
	
	@Override
	public Mono<EvaluationWithCriteriaDto> getEvaluationWithCriteria(long id) {
	    return evaluationResultRepository.findById(id)
	        .flatMap(evaluation -> {
	            Mono<TaskDefinition> taskMono = taskDefinitionRepository.findById(evaluation.getFkTaskId());
	            Mono<List<CriteriaScore>> criteriaListMono = criteriaScoreRepository.findByFkResultId(evaluation.getId()).collectList();

	            return Mono.zip(taskMono, criteriaListMono)
	                .map(tuple -> {
	                    TaskDefinition task = tuple.getT1();
	                    List<CriteriaScore> criteriaList = tuple.getT2();

	                    return new EvaluationWithCriteriaDto(
	                        evaluation.getId(),
	                        evaluation.getFkEmpId(),
	                        evaluation.getFkTaskId(),
	                        evaluation.getSubmitedAt(),
	                        evaluation.getTotalScore(),
	                        evaluation.getAiFeedback(),
	                        task.getTitle(),
	                        task.getTaskMaxScore(),
	                        commonMapper.mapFromCriteriaScoretoCriteriaScoreDto(criteriaList)
	                    );
	                });
	        });
	}

	@Override
	public Flux<TaskEvaluationOverviewDTO> getTaskEvaluationByTaskId(long taskId) {
		return evaluationResultCustomRepository.findTaskEvaluationsByTaskId(taskId);
	}

	


}
