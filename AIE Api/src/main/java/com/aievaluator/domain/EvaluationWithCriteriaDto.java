package com.aievaluator.domain;

import java.time.LocalDateTime;
import java.util.List;

public record EvaluationWithCriteriaDto(
    long id,
    long fkEmpId,
    long fkTaskId,
    LocalDateTime submitedAt,
    long totalScore,
    String aiFeedback,
    String taskTitle,
    Long taskMaxScore,
    List<CriteriaScoreDto> criteriaScores
) {}