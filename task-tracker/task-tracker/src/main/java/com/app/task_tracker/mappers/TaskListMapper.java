package com.app.task_tracker.mappers;

import com.app.task_tracker.dtos.TaskListDto;
import com.app.task_tracker.entities.TaskList;

public interface TaskListMapper {

    TaskList fromDto(TaskListDto taskListDto);

    TaskListDto toDto(TaskList taskList);
}
