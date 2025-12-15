package com.ivscheduler.customeexception;

import jakarta.validation.ValidationException;
import org.apache.commons.lang3.StringUtils;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Map;

// @RestControllerAdvice
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler
    public ResponseEntity<Object> handleNotFound(NotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(err("not_found", ex.getMessage()));
    }
    @ExceptionHandler
    public ResponseEntity<Object> handleDataAlreadyExist(DataAlreadyExistException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(err("Conflict", ex.getMessage()));
    }

    @ExceptionHandler
    public ResponseEntity<Object> handleValidation(ValidationException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err("validation_error", ex.getMessage()));
    }

   /* @ExceptionHandler(ConflictException.class)
    public ResponseEntity<Object> handleConflict(ConflictException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(err("conflict", ex.getMessage()));
    }*/

    @ExceptionHandler
    public ResponseEntity<Object> handleGeneric(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(err("internal_error", (StringUtils.isNotBlank(ex.getMessage()) ? ex.getMessage() : "Unexpected error")));
    }

    private Map<String, Object> err(String code, String message) {
        return Map.of("code", code, "message", message, "timestamp", Instant.now().toString());
    }
}