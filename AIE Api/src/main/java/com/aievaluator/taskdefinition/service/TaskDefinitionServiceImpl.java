package com.aievaluator.taskdefinition.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.reactive.TransactionalOperator;

import com.aievaluator.common.commonmapper.CommonMapper;
import com.aievaluator.domain.EmployeeTaskDashboardDto;
import com.aievaluator.domain.RubricItemDto;
import com.aievaluator.domain.TaskDefinitionDto;
import com.aievaluator.domain.TaskWithRubricsDto;
import com.aievaluator.modal.RubricItem;
import com.aievaluator.modal.TaskDefinition;
import com.aievaluator.rubricitem.dao.RubricItemRepository;
import com.aievaluator.taskdefinition.dao.TaskDefinitionRepository;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


/**
 * Implementation of the {@link TaskDefinitionService} interface.
 * This service handles task definitions and their associated rubric items,
 * providing methods for creating tasks, retrieving task details, and fetching tasks assigned to employees.
 */
@Service
@RequiredArgsConstructor
public class TaskDefinitionServiceImpl implements TaskDefinitionService {

	private final TaskDefinitionRepository taskDefinitionRepository;

	private final RubricItemRepository rubricItemRepository;

	private final CommonMapper commonMapper;

	private final TransactionalOperator txOperator;
	
    /**
     * Creates a new task with associated rubric items.
     *
     * @param taskWithRubricsDto DTO containing the task definition and rubric items to be created.
     * @return A Mono indicating the completion of the operation.
     */
	@Override
	public Mono<Void> createTaskWithRubrics(TaskWithRubricsDto taskWithRubricsDto) {
		

        TaskDefinitionDto taskDefinitionDto = taskWithRubricsDto.getTaskDefinitionDto();
        List<RubricItemDto> rubricItemDtos = taskWithRubricsDto.getRubricItemDtos();
        
        // Compute task max score
        long taskMaxScore = rubricItemDtos.stream()
            .mapToLong(RubricItemDto::maxScore)
            .sum();
	    
	    TaskDefinition taskDefinition = commonMapper.mapFromTaskDefinitionDtoToTaskDefinition(taskDefinitionDto);
	    taskDefinition.setTaskMaxScore(taskMaxScore); 
	    
	    return taskDefinitionRepository.save(taskDefinition)
	        .flatMap(savedTask ->
	            rubricItemRepository.saveAll(
	                Flux.fromIterable(rubricItemDtos).map(dto -> {
	                    RubricItem entity = commonMapper.mapFromRubricItemDtoToRubricItem(dto);
	                    entity.setFkTaskId(savedTask.getId());
	                    return entity;
	                })
	            ).then()
	        )
	        .as(txOperator::transactional);
	}
	
	
    /**
     * Fetches a specific task along with its rubric items based on the task ID.
     *
     * @param taskId The ID of the task to be retrieved.
     * @return A Mono containing the task definition with its rubric items.
     */
	@Override
    public Mono<TaskDefinitionDto> getTaskWithRubrics(long taskId) {
        return taskDefinitionRepository.findById(taskId) 
                .flatMap(taskDefinition -> 
                        rubricItemRepository.findByFkTaskId(taskId)
                                .collectList() 
                                .map(rubricItems -> {
                                    
                                    TaskDefinitionDto taskDefinitionDto = commonMapper.mapFromTaskDefinitionToTaskDefinitionDto(taskDefinition);
                                    taskDefinitionDto.setRubricItemDtos(commonMapper.mapFromRubricItemsToRubricItemDtos(rubricItems));
                                    return taskDefinitionDto;
                                })
                );
    }
	
    /**
     * Fetches all tasks assigned to a specific employee, along with their status.
     *
     * @param employeeId The ID of the employee whose tasks are to be retrieved.
     * @return A Flux containing task details with status for the specified employee.
     */
    @Override
    public Flux<EmployeeTaskDashboardDto> getEmployeeTasks(long employeeId) {
        return taskDefinitionRepository.findEmployeeTasksWithStatus(employeeId);
    }
    
    
    /**
     * Fetches all tasks in the system.
     *
     * @return A Flux containing the details of all tasks in the system.
     */
	@Override
	public Flux<TaskDefinitionDto> getAllTasks() {
		return taskDefinitionRepository.findAll().map(commonMapper::mapFromTaskDefinitionToTaskDefinitionDto);
	}



}
