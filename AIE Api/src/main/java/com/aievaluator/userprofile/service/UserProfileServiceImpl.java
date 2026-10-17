package com.aievaluator.userprofile.service;

import org.springframework.stereotype.Service;

import com.aievaluator.common.commonmapper.CommonMapper;
import com.aievaluator.common.constants.Constants;
import com.aievaluator.common.exceptions.InvalidCredentialsException;
import com.aievaluator.domain.LoginRequestDto;
import com.aievaluator.domain.UserProfileDto;
import com.aievaluator.userprofile.dao.UserProfileRepository;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class UserProfileServiceImpl implements UserProfileService {

	private final UserProfileRepository userProfileRepository;

	private final CommonMapper commonMapper;

	@Override
	public Mono<UserProfileDto> loginUser(LoginRequestDto loginRequestDto) {
		return userProfileRepository.findByEmailAndPassword(loginRequestDto.email(),loginRequestDto.password())
				.map(commonMapper::mapFromUserProfileToUserProfileDto)
				.switchIfEmpty(Mono.error(new InvalidCredentialsException(Constants.INALID_CREDENTIALS)));
	}

}
