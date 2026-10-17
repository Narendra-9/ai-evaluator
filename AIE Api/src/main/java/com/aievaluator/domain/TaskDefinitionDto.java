package com.aievaluator.domain;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TaskDefinitionDto {
	
	private long id;

	private String title;

	private String description;

	private String referenceSummary;
	
	private LocalDateTime createdDate;
	
	private LocalDateTime dueDate;
	
	private Long taskMaxScore;
	
	private List<RubricItemDto> rubricItemDtos;
}
