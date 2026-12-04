package com.example.httpdemo;

import jakarta.validation.ConstraintViolationException;
import org.springframework.data.core.PropertyReferenceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler
{
    // Validationsfehler (@Min, @Max, @NotBlank, @Pattern, etc.)
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Map<String, Object>> handleConstraintViolation(ConstraintViolationException ex)
    {
        List<String> violations = new ArrayList<>();
        ex.getConstraintViolations().forEach(violation -> violations.add(violation.getMessage()));
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT).body(
                Map.of(
                        "timestamp", OffsetDateTime.now(),
                        "status", 422,
                        "error", "Unprocessable Content",
                        "message", String.join(",", violations)
                )
        );
    }

    // Fehler durch falsche Benennung von Feldern in Request-Parametern
    @ExceptionHandler(PropertyReferenceException.class)
    public ResponseEntity<Map<String, Object>> handleConstraintViolation(PropertyReferenceException ex)
    {
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT).body(
                Map.of(
                        "timestamp", OffsetDateTime.now(),
                        "status", 422,
                        "error", "Unprocessable Content",
                        "message", ex.getMessage()
                )
        );
    }
}