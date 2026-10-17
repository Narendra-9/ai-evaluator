package com.aievaluator.modal;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Table("task_definition")
public class TaskDefinition {
	
	@Id
	@Column("id")
	private long id;
	
	@Column("title")
	private String title;
	
	@Column("description")
	private String description;
	
	@Column("reference_summary")
	private String referenceSummary;
	
	@Column("created_date")
	private LocalDateTime createdDate;
	
	@Column("due_date")
	private LocalDateTime dueDate;
	
	@Column("task_max_score")
	private Long taskMaxScore;
	
}
