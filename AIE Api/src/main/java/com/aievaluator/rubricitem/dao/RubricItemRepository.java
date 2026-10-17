package com.aievaluator.rubricitem.dao;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

import com.aievaluator.modal.RubricItem;

import reactor.core.publisher.Flux;

@Repository
public interface RubricItemRepository extends ReactiveCrudRepository<RubricItem, Long>{
	
	Flux<RubricItem> findByFkTaskId(long fkTaskId);
}
