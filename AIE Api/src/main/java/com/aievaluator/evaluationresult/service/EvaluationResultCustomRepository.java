package com.aievaluator.evaluationresult.service;

import java.time.LocalDateTime;

import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Repository;

import com.aievaluator.domain.EvaluationResultDto;
import com.aievaluator.domain.TaskEvaluationOverviewDTO;

import reactor.core.publisher.Flux;

@Repository
public class EvaluationResultCustomRepository {

    private final DatabaseClient databaseClient;

    public EvaluationResultCustomRepository(DatabaseClient databaseClient) {
        this.databaseClient = databaseClient;
    }

    public Flux<EvaluationResultDto> findEvaluationsWithTaskDetailsByEmpId(Long empId) {
        String query = """
            SELECT 
                er.id, er.fk_emp_id, er.fk_task_id, er.submited_at, er.total_score, er.ai_feedback,
                td.title AS task_title, td.task_max_score
            FROM evaluation_result er
            JOIN task_definition td ON er.fk_task_id = td.id
            WHERE er.fk_emp_id = :empId
        """;

        return databaseClient.sql(query)
            .bind("empId", empId)
            .map((row, meta) -> new EvaluationResultDto(
                row.get("id", Long.class),
                row.get("fk_emp_id", Long.class),
                row.get("fk_task_id", Long.class),
                row.get("submited_at", LocalDateTime.class),
                row.get("total_score", Long.class),
                row.get("ai_feedback", String.class),
                row.get("task_title", String.class),
                row.get("task_max_score", Long.class)
            ))
            .all();
    }
    
    
    public Flux<TaskEvaluationOverviewDTO> findTaskEvaluationsByTaskId(long taskId) {
        String query = """
                       SELECT 
                           up.id AS user_profile_id, 
                           up.name AS user_name, 
                           td.task_max_score, 
                           er.submited_at, 
                           er.total_score 
                       FROM 
                           user_profile up
                       JOIN 
                           evaluation_result er ON up.id = er.fk_emp_id
                       JOIN 
                           task_definition td ON td.id = er.fk_task_id
                       WHERE 
                           td.id = :taskId
                       """;

        return databaseClient.sql(query)
                             .bind("taskId", taskId)
                             .map((row, metadata) -> new TaskEvaluationOverviewDTO(
                                     row.get("user_profile_id", Long.class),
                                     row.get("user_name", String.class),
                                     row.get("task_max_score", Long.class),
                                     row.get("submited_at", LocalDateTime.class),
                                     row.get("total_score", Long.class)
                             ))
                             .all();
    }

}
