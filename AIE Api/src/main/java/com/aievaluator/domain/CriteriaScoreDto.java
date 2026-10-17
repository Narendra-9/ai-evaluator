package com.aievaluator.domain;

public record CriteriaScoreDto(
    long id,
    long fkResultId,
    String criteriaName,
    long score,
    long maxScore,
    String comment
) {}
