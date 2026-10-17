package com.aievaluator.taskdefinition.resource;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aievaluator.domain.EmployeeTaskDashboardDto;
import com.aievaluator.domain.TaskDefinitionDto;
import com.aievaluator.domain.TaskWithRubricsDto;
import com.aievaluator.taskdefinition.service.TaskDefinitionService;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * REST controller for handling task definitions and rubrics. Provides endpoints
 * to create tasks, fetch task details, and retrieve tasks assigned to
 * employees.
 */
@RestController
@RequestMapping("api/tasks")
@RequiredArgsConstructor
public class TaskDefinitionResource {

	private final TaskDefinitionService taskDefinitionService;

	/**
	 * Creates a new task with associated rubric items.
	 *
	 * @param taskWithRubricsDto DTO containing the task details along with rubric
	 *                           items.
	 * @return A response entity with HTTP status 201 (Created) if the task is
	 *         successfully created.
	 */
	@PostMapping
	public Mono<ResponseEntity<Void>> createTaskWithRubrics(@RequestBody TaskWithRubricsDto taskWithRubricsDto) {

		return taskDefinitionService.createTaskWithRubrics(taskWithRubricsDto)
				.then(Mono.just(new ResponseEntity<Void>(HttpStatus.CREATED))); // Return Created Status
	}

    /**
     * Fetches a specific task along with its rubric items based on the task ID.
     *
     * @param taskId The ID of the task to fetch.
     * @return A response entity containing the task details with rubric items, or HTTP status 404 (Not Found) if the task does not exist.
     */
	@GetMapping("/{taskId}")
	public Mono<ResponseEntity<TaskDefinitionDto>> getTaskWithRubrics(@PathVariable long taskId) {
		return taskDefinitionService.getTaskWithRubrics(taskId)
				.map(taskDefinitionDto -> ResponseEntity.ok().body(taskDefinitionDto)) // Return OK with task details
				.defaultIfEmpty(ResponseEntity.notFound().build()); // Return NOT FOUND if no task found
	}

    /**
     * Fetches all tasks assigned to a specific employee, along with their status.
     *
     * @param employeeId The ID of the employee whose tasks are to be fetched.
     * @return A response entity containing a stream of tasks for the employee.
     */
	@GetMapping("/employee/{employeeId}")
	public ResponseEntity<Flux<EmployeeTaskDashboardDto>> getEmployeeTasks(@PathVariable long employeeId) {
		Flux<EmployeeTaskDashboardDto> taskFlux = taskDefinitionService.getEmployeeTasks(employeeId);
		return ResponseEntity.ok().body(taskFlux); // Wrap the Flux in a ResponseEntity
	}

    /**
     * Fetches all tasks in the system (without rubric items).
     *
     * @return A response entity containing a stream of all tasks.
     */
	@GetMapping
	public ResponseEntity<Flux<TaskDefinitionDto>> getAllTasks() {
		Flux<TaskDefinitionDto> taskDefinitionDtoFlux = taskDefinitionService.getAllTasks();
		return ResponseEntity.ok().body(taskDefinitionDtoFlux);
	}
}
