package com.aievaluator.modal;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Table("rubric_item")
public class RubricItem {

	@Id
	@Column("id")
	private long id;

	@Column("fk_task_id")
	private long fkTaskId;

	@Column("criteria_name")
	private String criteriaName;

	@Column("description")	
	private String description;

	@Column("max_score")
	private long maxScore;

}
