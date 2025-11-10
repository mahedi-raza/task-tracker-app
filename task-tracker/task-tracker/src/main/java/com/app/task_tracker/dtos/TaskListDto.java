package com.app.task_tracker.dtos;

import java.util.List;


/**
 * Response DTO (read-only) for returning a task list along with its tasks.
 * This is also a read-only structure → ideal usage for record.
 * The UI only consumes the data to display it, not to modify it.
 * Hence, no setters or mutable logic here.
 */


public record TaskListDto(
        Long id,
        String title,
        String description,
        Integer count,              // number of tasks in the list
        Double progress,            // completion status (e.g., 0.0 - 1.0)
        List<TaskDto> tasks         // nested tasks belonging to this list
) {
}
