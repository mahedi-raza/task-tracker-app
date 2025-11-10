package com.app.task_tracker.services.Impl;

import com.app.task_tracker.entities.TaskList;
import com.app.task_tracker.repositories.TaskListRepository;
import com.app.task_tracker.services.TaskListService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class TaskListServiceImpl implements TaskListService {

    private TaskListRepository taskListRepository;

    public TaskListServiceImpl(TaskListRepository taskListRepository) {
        this.taskListRepository = taskListRepository;
    }


    @Override
    public List<TaskList> listTaskLists() {
        return taskListRepository.findAll();
    }

    @Override
    public TaskList createTaskList(TaskList taskList) {
        if (taskList.getId() != null){
            throw new IllegalArgumentException("Task List already has an ID.");
        }

        if (taskList.getTitle() == null || taskList.getTitle().isBlank()) {
            throw new IllegalArgumentException("Task List title must be present.");
        }

        LocalDateTime now = LocalDateTime.now();
        taskList.setCreated(now); // your entity has created field
        taskList.setUpdated(now); // your entity has updated field

        // Save the entity and return the saved instance (which contains generated id)
        TaskList saved = taskListRepository.save(taskList);
        return saved;
    }

    @Override
    public Optional<TaskList> getTaskList(Long taskListId) {
        return taskListRepository.findById(taskListId);
    }

    @Override
    public TaskList updateTaskList(Long taskListId, TaskList taskList) {
        if (taskList.getId() == null) {
            throw new IllegalArgumentException("Task List must have an ID.");
        };

        if (!Objects.equals(taskList.getId(), taskListId)) {
            throw new IllegalArgumentException("Attempting to change task list ID, this is not permitted!");
        }

        TaskList existingTaskList = taskListRepository.findById(taskListId).orElseThrow(() ->
                new IllegalArgumentException("Task list not found!"));

        existingTaskList.setTitle(taskList.getTitle());
        existingTaskList.setDescription(taskList.getDescription());
        existingTaskList.setUpdated(LocalDateTime.now());
        return taskListRepository.save(existingTaskList);
    }

    @Override
    public void deleteTaskList(Long taskListId) {
        taskListRepository.deleteById(taskListId);
    }
}
