package com.app.task_tracker.mappers.Impl;

import com.app.task_tracker.dtos.TaskListDto;
import com.app.task_tracker.entities.Task;
import com.app.task_tracker.entities.TaskList;
import com.app.task_tracker.entities.TaskStatus;
import com.app.task_tracker.mappers.TaskListMapper;
import com.app.task_tracker.mappers.TaskMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class TaskListMapperImpl implements TaskListMapper {

    private final TaskMapper taskMapper;            // Needed to convert tasks inside a task list.

    // Spring injects TaskMapper here - Dependency Injection
    public TaskListMapperImpl(TaskMapper taskMapper) {
        this.taskMapper = taskMapper;
    }

    @Override
    public TaskList fromDto(TaskListDto taskListDto) {

        // Convert List<TaskDto> → List<Task> safely
        // If tasks list is null → return null (avoid null pointer exception)

        return new TaskList(
                taskListDto.id(),
                taskListDto.title(),
                taskListDto.description(),
                Optional.ofNullable(taskListDto.tasks())
                        .map(tasks -> tasks.stream()
                                .map(taskMapper::fromDto)       // Convert each TaskDto → Task
                                .toList()
                        ).orElse(null),
                null,               // created date will be set later
                null                       // updated date will be set later
        );
    }

    @Override
    public TaskListDto toDto(TaskList taskList) {
        return new TaskListDto(
                taskList.getId(),
                taskList.getTitle(),
                taskList.getDescription(),

                // count how many tasks exist; if list is null → return 0
                Optional.ofNullable(taskList.getTasks())
                        .map(List::size)
                        .orElse(0),

                // Calculate progress (closed tasks / total tasks)
                calculateTaskListProgress(taskList.getTasks()),

                // Convert List<Task> → List<TaskDto> safely
                Optional.ofNullable(taskList.getTasks())
                        .map(tasks ->
                                tasks.stream().map(taskMapper::toDto).toList()      // Convert each Task → TaskDto
                        ).orElse(null)
        );
    }


    /**
     * Calculate progress:
     * (Number of CLOSED tasks) / (Total tasks)
     */

    private Double calculateTaskListProgress(List<Task> tasks){
        if (null == tasks) {
            return null;
        }

        // Count how many tasks have CLOSED status
        long closedTaskCount = tasks.stream().filter(task ->
                TaskStatus.CLOSED == task.getStatus()
        ).count();

        // Return ratio (e.g., 0.5 means 50% tasks completed)
        return (double) closedTaskCount / tasks.size();
    }
}
