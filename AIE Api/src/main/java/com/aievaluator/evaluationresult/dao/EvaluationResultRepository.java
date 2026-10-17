package com.aievaluator.evaluationresult.dao;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

import com.aievaluator.modal.EvaluationResult;

import reactor.core.publisher.Flux;


@Repository
public interface EvaluationResultRepository extends ReactiveCrudRepository<EvaluationResult, Long>{
	
	Flux<EvaluationResult> findByFkEmpId(long fkEmpId);

}
