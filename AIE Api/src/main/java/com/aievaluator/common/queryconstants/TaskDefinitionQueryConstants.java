package com.aievaluator.common.queryconstants;

/**
 * Contains SQL query constants related to task definitions.
 * 
 * <p>
 * This class is not meant to be instantiated.
 * </p>
 */
public final class TaskDefinitionQueryConstants {

	// Prevent instantiation
	private TaskDefinitionQueryConstants() {
		throw new UnsupportedOperationException(
				"TaskDefinitionQueryConstants is a utility class and cannot be instantiated.");
	}

	public static final String GET_EMPLOYEE_TASKS_WITH_STATUS = """
			SELECT
			    t.id AS task_id,
			    t.title,
			    t.created_date,
			    t.due_date,
			    CASE
			        WHEN e.submited_at IS NOT NULL THEN 'SUBMITTED'
			        ELSE 'PENDING'
			    END AS status
			FROM
			    task_definition t
			LEFT JOIN
			    (
			        SELECT
			            fk_task_id,
			            fk_emp_id,
			            submited_at
			        FROM
			            evaluation_result
			        WHERE
			            fk_emp_id = :empId
			        ORDER BY
			            submited_at DESC
			        LIMIT 1
			    ) e
			ON
			    t.id = e.fk_task_id

			    	    """;
}
