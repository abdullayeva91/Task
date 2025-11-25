package com.task.task.exceptions;


import com.task.task.exceptions.custom.AdopterHasRequestsException;
import com.task.task.exceptions.custom.PetHasRequestsException;
import com.task.task.exceptions.custom.PetNotAvailableException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandling {
    @ExceptionHandler({
            AdopterHasRequestsException.class,
            PetHasRequestsException.class,
            PetNotAvailableException.class
    })
    public ResponseEntity<ErrorResponse> handleConflict(RuntimeException ex) {
        HttpStatus status = HttpStatus.CONFLICT; // 409
        ErrorResponse response = new ErrorResponse(status, ex.getMessage());
        return new ResponseEntity<>(response, status);
    }

    // --- 400 BAD REQUEST Handlers (Validation Errors) ---
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationExceptions(
            MethodArgumentNotValidException ex) {

        // Bütün validasiya xətalarını toplayır
        StringBuilder detailedMessage = new StringBuilder("Validation failed: ");
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            detailedMessage.append(error.getField())
                    .append(" - ")
                    .append(error.getDefaultMessage())
                    .append("; ");
        });

        HttpStatus status = HttpStatus.BAD_REQUEST;
        ErrorResponse response = new ErrorResponse(status, detailedMessage.toString());

        return new ResponseEntity<>(response, status);
    }

    // --- 500 INTERNAL SERVER ERROR Handler (Fallback) ---
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleAllExceptions(Exception ex) {
        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
        ErrorResponse response = new ErrorResponse(status, "An unexpected error occurred: " + ex.getMessage());
        return new ResponseEntity<>(response, status);
    }
}


