package com.aievaluator.userprofile.resource;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aievaluator.common.ApiGenericResponse;
import com.aievaluator.common.constants.Constants;
import com.aievaluator.domain.LoginRequestDto;
import com.aievaluator.domain.UserProfileDto;
import com.aievaluator.userprofile.service.UserProfileService;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

/**
 * REST controller for handling user-related operations, including user login.
 * This controller exposes an endpoint to log in a user and return the corresponding user profile information.
 */
@RestController
@RequestMapping("api/user")
@RequiredArgsConstructor
public class UserProfileResource {

	private final UserProfileService userProfileService;

    /**
     * Logs in a user by validating the provided login credentials and returning the user's profile.
     * 
     * @param loginRequest The login request containing the username and password.
     * @return A Mono containing the response entity with a successful status and the user profile details.
     */
	@PostMapping(path = "/login")
	public Mono<ResponseEntity<ApiGenericResponse<UserProfileDto>>> loginUser(@RequestBody LoginRequestDto loginRequest) {
		return userProfileService.loginUser(loginRequest).map(response -> {
			ApiGenericResponse<UserProfileDto> apiGenericResponse = ApiGenericResponse.success(response,
					Constants.LOGIN_MESSAGE);
			return new ResponseEntity<>(apiGenericResponse, HttpStatus.OK);
		});
	}

}
	