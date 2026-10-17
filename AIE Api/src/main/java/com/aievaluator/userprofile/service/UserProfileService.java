package com.aievaluator.userprofile.service;

import com.aievaluator.domain.LoginRequestDto;
import com.aievaluator.domain.UserProfileDto;

import reactor.core.publisher.Mono;

public interface UserProfileService {

	Mono<UserProfileDto> loginUser(LoginRequestDto loginRequestDto);
 
}
