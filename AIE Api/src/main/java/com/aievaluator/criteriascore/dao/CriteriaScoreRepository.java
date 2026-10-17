package com.aievaluator.criteriascore.dao;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

import com.aievaluator.modal.CriteriaScore;

import reactor.core.publisher.Flux;

@Repository
public interface CriteriaScoreRepository extends ReactiveCrudRepository<CriteriaScore, Long>{
	
	Flux<CriteriaScore> findByFkResultId(long fkResultId);
}
