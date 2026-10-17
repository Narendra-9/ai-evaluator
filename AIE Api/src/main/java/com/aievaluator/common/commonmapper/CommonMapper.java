package com.aievaluator.common.commonmapper;

import java.util.List;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import com.aievaluator.domain.CriteriaScoreDto;
import com.aievaluator.domain.EvaluationResultDto;
import com.aievaluator.domain.RubricItemDto;
import com.aievaluator.domain.TaskDefinitionDto;
import com.aievaluator.domain.UserProfileDto;
import com.aievaluator.modal.CriteriaScore;
import com.aievaluator.modal.EvaluationResult;
import com.aievaluator.modal.RubricItem;
import com.aievaluator.modal.TaskDefinition;
import com.aievaluator.modal.UserProfile;

/**
 * CommonMapper is a MapStruct interface used to convert between domain (entity) and DTO classes.
 * This interface provides mapping methods for various models used in the application.
 * MapStruct will generate the implementation at compile-time.
 */
@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CommonMapper {

    /**
     * Maps a {@link UserProfile} entity to a {@link UserProfileDto}.
     *
     * @param userProfile the UserProfile entity
     * @return the mapped UserProfileDto
     */
    UserProfileDto mapFromUserProfileToUserProfileDto(UserProfile userProfile);

    /**
     * Maps a {@link TaskDefinitionDto} to a {@link TaskDefinition} entity.
     *
     * @param taskDefinitionDto the TaskDefinitionDto
     * @return the mapped TaskDefinition entity
     */
    TaskDefinition mapFromTaskDefinitionDtoToTaskDefinition(TaskDefinitionDto taskDefinitionDto);

    /**
     * Maps a {@link TaskDefinition} entity to a {@link TaskDefinitionDto}, ignoring unmapped fields.
     *
     * @param taskDefinition the TaskDefinition entity
     * @return the mapped TaskDefinitionDto
     */
    @BeanMapping(unmappedTargetPolicy = ReportingPolicy.IGNORE)
    TaskDefinitionDto mapFromTaskDefinitionToTaskDefinitionDto(TaskDefinition taskDefinition);

    /**
     * Maps a {@link RubricItem} entity to a {@link RubricItemDto}.
     *
     * @param rubricItem the RubricItem entity
     * @return the mapped RubricItemDto
     */
    RubricItemDto mapFromRubricItemToRubricItemDto(RubricItem rubricItem);

    /**
     * Maps a {@link RubricItemDto} to a {@link RubricItem} entity.
     *
     * @param dto the RubricItemDto
     * @return the mapped RubricItem entity
     */
    RubricItem mapFromRubricItemDtoToRubricItem(RubricItemDto dto);

    /**
     * Maps a list of {@link RubricItem} entities to a list of {@link RubricItemDto}s.
     *
     * @param rubricItems the list of RubricItem entities
     * @return the list of mapped RubricItemDto objects
     */
    List<RubricItemDto> mapFromRubricItemsToRubricItemDtos(List<RubricItem> rubricItems);

    /**
     * Maps an {@link EvaluationResult} entity to an {@link EvaluationResultDto}.
     *
     * @param evaluationResult the EvaluationResult entity
     * @return the mapped EvaluationResultDto
     */
    EvaluationResultDto mapFromEvaluationResultToEvaluationResultDto(EvaluationResult evaluationResult);

    /**
     * Maps a list of {@link CriteriaScore} entities to a list of {@link CriteriaScoreDto}s.
     *
     * @param criteriaScores the list of CriteriaScore entities
     * @return the list of mapped CriteriaScoreDto objects
     */
    List<CriteriaScoreDto> mapFromCriteriaScoretoCriteriaScoreDto(List<CriteriaScore> criteriaScores);
}
