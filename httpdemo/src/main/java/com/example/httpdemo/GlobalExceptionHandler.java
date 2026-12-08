package com.example.httpdemo;

import jakarta.validation.ConstraintViolationException;
import org.springframework.data.core.PropertyReferenceException;
import org.springframework.http.HttpStatus;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.ArrayList;
import java.util.List;

@ControllerAdvice
public class GlobalExceptionHandler
{
    // Validationsfehler (@Min, @Max, @NotBlank, @Pattern, etc.)
    @ExceptionHandler(ConstraintViolationException.class)
    public ErrorResponse handleConstraintViolation(ConstraintViolationException ex)
    {
        List<String> violations = new ArrayList<>();
        ex.getConstraintViolations().forEach(violation -> violations.add(violation.getMessage()));
        return buildUnprocessableContentResponse(ex, String.join(",", violations));
    }

    // Fehler durch falsche Benennung von Feldern in Request-Parametern
    @ExceptionHandler(PropertyReferenceException.class)
    public ErrorResponse handleConstraintViolation(PropertyReferenceException ex)
    {
        return buildUnprocessableContentResponse(ex, ex.getMessage());
    }

    private ErrorResponse buildUnprocessableContentResponse(Exception ex, String violations)
    {
        return ErrorResponse.create(ex, HttpStatus.UNPROCESSABLE_CONTENT, violations);
    }

    // Ressource nicht gefunden
    @ExceptionHandler(ResourceNotFoundException.class)
    public ErrorResponse handleResourceNotFound(ResourceNotFoundException ex)
    {
        return ErrorResponse.create(ex, HttpStatus.NOT_FOUND, ex.getDescription());
    }
}