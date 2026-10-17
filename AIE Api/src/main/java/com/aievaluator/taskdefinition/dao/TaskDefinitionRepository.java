package com.aievaluator.taskdefinition.dao;

import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

import com.aievaluator.common.queryconstants.TaskDefinitionQueryConstants;
import com.aievaluator.domain.EmployeeTaskDashboardDto;
import com.aievaluator.modal.TaskDefinition;

import reactor.core.publisher.Flux;

@Repository
public interface TaskDefinitionRepository extends ReactiveCrudRepository<TaskDefinition, Long>{
	
	@Query(TaskDefinitionQueryConstants.GET_EMPLOYEE_TASKS_WITH_STATUS)
	Flux<EmployeeTaskDashboardDto> findEmployeeTasksWithStatus(long empId);
}
