package com.aievaluator.modal;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import com.aievaluator.common.constants.RoleEnum;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Table("user_profile")
public class UserProfile {

	@Id
	@Column("id")
	private long id;
	
	@Column("name")
	private String name;
	
	@Column("email")
	private String email;
	
	@Column("password")
	private String password;
	
	@Column("role")
	private RoleEnum role;

}
