package com.app.task_tracker.mappers;

import com.app.task_tracker.dtos.TaskDto;
import com.app.task_tracker.entities.Task;

public interface TaskMapper {

    Task fromDto(TaskDto taskDto);

    TaskDto toDto(Task task);
}
