package com.aievaluator.domain;

import java.time.LocalDateTime;

public record TaskEvaluationOverviewDTO(
        long userProfileId,
        String userName,
        Long taskMaxScore,
        LocalDateTime submittedAt,
        long totalScore
) { }
