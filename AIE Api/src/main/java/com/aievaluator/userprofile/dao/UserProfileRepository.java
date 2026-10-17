package com.aievaluator.userprofile.dao;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;

import com.aievaluator.modal.UserProfile;

import reactor.core.publisher.Mono;

public interface UserProfileRepository extends ReactiveCrudRepository<UserProfile, Long> {
	
	Mono<UserProfile> findByEmailAndPassword(String email, String password);
	
}
