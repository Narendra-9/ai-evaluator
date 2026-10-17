package com.aievaluator.taskdefinition.service;

import com.aievaluator.domain.EmployeeTaskDashboardDto;
import com.aievaluator.domain.TaskDefinitionDto;
import com.aievaluator.domain.TaskWithRubricsDto;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface TaskDefinitionService {
		
	Mono<Void> createTaskWithRubrics(TaskWithRubricsDto taskWithRubricsDto);
	
	Mono<TaskDefinitionDto> getTaskWithRubrics(long taskId);
	
	Flux<EmployeeTaskDashboardDto> getEmployeeTasks(long employeeId);
	
	Flux<TaskDefinitionDto> getAllTasks();
	
}
