package com.app.task_tracker.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;


// This class converts IllegalArgumentExceptions into a JSON error payload with status 400 and a short message.


@ControllerAdvice
public class GlobalExceptionHandler {

    // method that transform exceptions into HTTP responses.

    @ExceptionHandler({IllegalArgumentException.class})         // when an IllegalArgumentException is
                                                            // thrown in any controller, call this method.
    public ResponseEntity<ErrorResponse> handleExceptions(
            RuntimeException ex, WebRequest request
    ) {
        ErrorResponse errorResponse = new ErrorResponse(            // Builds an ErrorResp record with:
                HttpStatus.BAD_REQUEST.value(),                         // HttpStatus Code (400)
                ex.getMessage(),                                        // message = exception's msg
                request.getDescription(false)             // details = req description
        );

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }
}
