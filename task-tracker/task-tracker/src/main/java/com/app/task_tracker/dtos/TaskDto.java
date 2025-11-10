package com.app.task_tracker.dtos;

import com.app.task_tracker.entities.TaskPriority;
import com.app.task_tracker.entities.TaskStatus;

import java.time.LocalDateTime;

/**
 * Response DTO (read-only) used to send task data to the frontend.
 * Why record?
 * - DTO is only used for viewing/displaying data (not editing directly).
 * - No setters are needed → data sent to UI should not be modified.
 * - Records are concise and automatically provide getters + equals + hashCode.
 */


public record TaskDto(
        Long id,
        String title,
        String description,
        LocalDateTime dueDate,
        TaskPriority priority,
        TaskStatus status
) {
}
