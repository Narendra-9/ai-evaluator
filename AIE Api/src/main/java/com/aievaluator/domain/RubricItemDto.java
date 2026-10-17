package com.aievaluator.domain;

public record RubricItemDto(
    long id,
    long fkTaskId,
    String criteriaName,
    String description,
    long maxScore
) {}
