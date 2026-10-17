package com.aievaluator.domain;

import java.time.LocalDateTime;

public record EmployeeTaskDashboardDto(
	    long taskId,
	    String title,
	    LocalDateTime createdDate,
	    LocalDateTime dueDate,
	    String status 
	) {}
