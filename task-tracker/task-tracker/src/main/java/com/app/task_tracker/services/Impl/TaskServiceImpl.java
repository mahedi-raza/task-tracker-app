package com.app.task_tracker.services.Impl;

import com.app.task_tracker.entities.Task;
import com.app.task_tracker.entities.TaskList;
import com.app.task_tracker.entities.TaskPriority;
import com.app.task_tracker.entities.TaskStatus;
import com.app.task_tracker.repositories.TaskListRepository;
import com.app.task_tracker.repositories.TaskRepository;
import com.app.task_tracker.services.TaskService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final TaskListRepository taskListRepository;

    public TaskServiceImpl(TaskRepository taskRepository, TaskListRepository taskListRepository) {
        this.taskRepository = taskRepository;
        this.taskListRepository = taskListRepository;
    }

    @Override
    public List<Task> listTasks(Long taskListId) {
        return taskRepository.findByTaskListId(taskListId);
    }

    @Override
    public Task createTask(Long taskListId, Task task) {

        // If the task already has an ID, it means it is not new. So we throw an error.
        if (task.getId()!= null){
            throw new IllegalArgumentException("Task already has an ID.");
        }

        // If task title is missing or empty, throw an error.
        if (task.getTitle() == null || task.getTitle().isBlank()) {
            throw new IllegalArgumentException("Task must have a title");
        }

        // If user did not provide priority, set default to MEDIUM.
        TaskPriority taskPriority = Optional.ofNullable(task.getPriority())
                .orElse(TaskPriority.MEDIUM);

        // New task will always start in OPEN status.
        TaskStatus taskStatus = TaskStatus.OPEN;

        // Find task list by its ID. If not found, throw error.
        TaskList taskList = taskListRepository.findById(taskListId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid Task List ID Provider!"));

        // Store the current date and time for createdAt and updatedAt.
        LocalDateTime now = LocalDateTime.now();

        // Create a new Task object to save in database (we do not use input object directly).
        Task taskToSave = new Task(
                null,                    // ID = null → database will generate it
                task.getTitle(),            // Task title given by user
                task.getDescription(),      // Task description (can be optional)
                task.getDueDate(),          // Due date given by user
                taskStatus,                 // Status set to OPEN
                taskPriority,               // Priority selected or default MEDIUM
                taskList,                   // Link this task to the TaskList we found
                now,                        // createdAt timestamp
                now                         // updatedAt timestamp
        );

        // Save the new task in database and return it.
        return taskRepository.save(taskToSave);
    }

    @Override
    public Optional<Task> getTask(Long taskListId, Long taskId) {
        return taskRepository.findByTaskListIdAndId(taskListId, taskId);
    }

    @Override
    public Task updateTask(Long taskListId, Long taskId, Task task) {

        // Task must have an ID
        if (task.getId() == null){
            throw new IllegalArgumentException("Task must have an ID.");
        }

        // Task Id from URL and Request Body must match
        if (!Objects.equals(taskId, task.getId())){
            throw new IllegalArgumentException("Task Ids do not match!");
        }

        if (task.getPriority() == null){
            throw new IllegalArgumentException("Task must have a valid priority!");
        }

        // Find existing task
        Task existingTask = taskRepository.findByTaskListIdAndId(taskListId, taskId)
                .orElseThrow(() -> new IllegalArgumentException("Task not found!"));

        TaskStatus status = Optional.ofNullable(task.getStatus())
                .orElse(existingTask.getStatus());

        // Update fields
        existingTask.setTitle(task.getTitle());
        existingTask.setDescription(task.getDescription());
        existingTask.setDueDate(task.getDueDate());
        existingTask.setPriority(task.getPriority());
        existingTask.setStatus(status);
        existingTask.setUpdated(LocalDateTime.now());

        return taskRepository.save(existingTask);
    }

    @Transactional
    @Override
    public void deleteTask(Long taskListId, Long taskId) {
        taskRepository.deleteByTaskListIdAndId(taskListId, taskId);
    }


}
