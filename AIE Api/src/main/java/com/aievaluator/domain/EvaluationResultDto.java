package com.aievaluator.domain;

import java.time.LocalDateTime;

public record EvaluationResultDto(
    long id,
    long fkEmpId,
    long fkTaskId,
    LocalDateTime submitedAt,
    long totalScore,
    String aiFeedback,
    String taskTitle,
    Long taskMaxScore
) {}
