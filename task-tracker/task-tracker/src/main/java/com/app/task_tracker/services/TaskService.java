package com.app.task_tracker.services;

import com.app.task_tracker.entities.Task;
import com.app.task_tracker.entities.TaskList;

import java.util.List;
import java.util.Optional;


public interface TaskService {

    List<Task> listTasks(Long taskListId);

    Task createTask(Long taskListId, Task task);

    Optional<Task> getTask(Long taskListId, Long taskId);

    Task updateTask(Long taskListId, Long taskId, Task task);

    void deleteTask(Long taskListId, Long taskId);
}
