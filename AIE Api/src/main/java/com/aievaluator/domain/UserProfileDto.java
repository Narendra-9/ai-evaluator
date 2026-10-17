package com.aievaluator.domain;

import com.aievaluator.common.constants.RoleEnum;

import lombok.Data;

@Data
public class UserProfileDto {

	private long id;
	private String email;
	private String name ;
	private RoleEnum role;
	
}
