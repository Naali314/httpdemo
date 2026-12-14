package com.example.httpdemo;

import com.example.httpdemo.exception.ResourceExistsException;
import jakarta.validation.ConstraintViolationException;
import org.springframework.data.core.PropertyReferenceException;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.List;

import static org.springframework.http.HttpStatus.*;

@RestControllerAdvice
public class GlobalExceptionHandler
{
    // Validationsfehler (@Min, @Max, @NotBlank, @Pattern, etc.)
    @ExceptionHandler(ConstraintViolationException.class)
    public ProblemDetail handleConstraintViolation(ConstraintViolationException ex)
    {
        List<String> violations = new ArrayList<>();
        ex.getConstraintViolations().forEach(violation -> violations.add(violation.getMessage()));
        return buildUnprocessableContentResponse(String.join(",", violations));
    }

    // Fehler durch falsche Benennung von Feldern in Request-Parametern
    // bspw. Aufruf der GET Suche mit sortProperty=idd statt sortProperty=id o.ä.
    @ExceptionHandler(PropertyReferenceException.class)
    public ProblemDetail handlePropertyNotProperlyReferenced(PropertyReferenceException ex)
    {
        return buildUnprocessableContentResponse(ex.getMessage());
    }

    private ProblemDetail buildUnprocessableContentResponse(String violations)
    {
        return ProblemDetail.forStatusAndDetail(UNPROCESSABLE_CONTENT, violations);
    }

    // Ressource nicht gefunden
    @ExceptionHandler(ResourceNotFoundException.class)
    public ProblemDetail handleResourceNotFound(ResourceNotFoundException ex)
    {
        return ProblemDetail.forStatusAndDetail(NOT_FOUND, ex.getDescription());
    }

    // Konflikt (Unique Keys) TODO check ob hier mehr reinspielt als nur Unique Keys (garantiert tut es das)
    @ExceptionHandler(ResourceExistsException.class)
    public ProblemDetail handleConflict(ResourceExistsException ex)
    {
        return ProblemDetail.forStatusAndDetail(CONFLICT, ex.getDescription());
    }
}