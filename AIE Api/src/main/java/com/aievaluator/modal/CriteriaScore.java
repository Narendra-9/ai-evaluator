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
@Table("criteria_score")
public class CriteriaScore {

	@Id
	@Column("id")
	private long id;

	@Column("fk_result_id")
	private long fkResultId;
	
	@Column("criteria_name")
	private String criteriaName;
	
	@Column("score")
	private long score;
	
	@Column("max_score")
	private Long maxScore;
	
	@Column("comment")
	private String comment;

}
