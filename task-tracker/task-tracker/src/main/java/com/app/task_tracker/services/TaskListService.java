package com.app.task_tracker.services;

import com.app.task_tracker.entities.TaskList;

import java.util.List;
import java.util.Optional;

public interface TaskListService {

    List<TaskList> listTaskLists();

    TaskList createTaskList(TaskList taskList);

    Optional<TaskList> getTaskList(Long taskListId);

    TaskList updateTaskList(Long taskListId, TaskList taskList);

    void deleteTaskList(Long taskListId);
}
