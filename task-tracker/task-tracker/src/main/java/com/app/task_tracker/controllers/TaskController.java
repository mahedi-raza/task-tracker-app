package com.app.task_tracker.controllers;

import com.app.task_tracker.dtos.TaskDto;
import com.app.task_tracker.entities.Task;
import com.app.task_tracker.mappers.TaskMapper;
import com.app.task_tracker.services.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/api/task-lists/{task_list_id}/tasks")
public class TaskController {

    private final TaskService taskService;
    private final TaskMapper taskMapper;


    public TaskController(TaskService taskService, TaskMapper taskMapper) {
        this.taskService = taskService;
        this.taskMapper = taskMapper;
    }

    @GetMapping
    public List<TaskDto> listTasks(@PathVariable("task_list_id") Long taskListId) {
        return taskService.listTasks(taskListId)
                .stream()
                .map(taskMapper::toDto)
                .toList();
    }


    @PostMapping
    public TaskDto createTask(
            @PathVariable("task_list_id") Long taskListId,
            @RequestBody TaskDto taskDto) {             // Take task data from request body

        // Convert the TaskDto (data transfer object) into Task entity object
        Task createdTask = taskService.createTask(
                taskListId,
                taskMapper.fromDto(taskDto)
        );

        // Convert the saved Task entity back to TaskDto before sending response
        return taskMapper.toDto(createdTask);
    }


    @GetMapping(path = "/{task_id}")
    public Optional<TaskDto> getTask(
            @PathVariable("task_list_id") Long taskListId,
            @PathVariable("task_id") Long taskId
    ) {
        return taskService.getTask(taskListId, taskId).map(taskMapper:: toDto);
    }


    @PutMapping(path = "/{task_id}")
    public TaskDto updateTask(
            @PathVariable("task_list_id") Long taskListId,
            @PathVariable("task_id") Long taskId,
            @RequestBody TaskDto taskDto
    ) {

        Task updatedTask = taskService.updateTask(
                taskListId,
                taskId,
                taskMapper.fromDto(taskDto));

        return taskMapper.toDto(updatedTask);
    }


    @DeleteMapping(path = "/{task_id}")
    public void deleteTask(
            @PathVariable("task_list_id") Long taskListId,
            @PathVariable("task_id") Long taskId
    ) {
        taskService.deleteTask(taskListId, taskId);
    }
}
