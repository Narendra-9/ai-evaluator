package com.aievaluator.domain;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TaskWithRubricsDto {

    private TaskDefinitionDto taskDefinitionDto;
    private List<RubricItemDto> rubricItemDtos;
}
