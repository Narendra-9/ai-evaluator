package com.aievaluator.modal;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Table("evaluation_result")
public class EvaluationResult {

	@Id
	@Column("id")
	private long id;

	@Column("fk_emp_id")
	private long fkEmpId;

	@Column("fk_task_id")
	private long fkTaskId;

	@Column("submited_at")
	private LocalDateTime submitedAt;

	@Column("total_score")
	private long totalScore;

	@Column("ai_feedback")
	private String aiFeedback;

}
