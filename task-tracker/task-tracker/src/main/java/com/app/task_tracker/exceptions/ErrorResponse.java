package com.app.task_tracker.exceptions;


// A record that holds 3 simple fields for the error resp body:
    // status (http code)
    // message (exception's msg)
    // details (extra info like req path)
public record ErrorResponse(
        int status,
        String message,
        String details
) {
}
