package org.example.budgeting.infrastructure.handler;

import org.example.budgeting.application.exception.CategoryAlreadyExistException;
import org.example.budgeting.application.exception.CategoryNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(value = CategoryAlreadyExistException.class)
    public ResponseEntity<String> handleCategoryAlreadyExist(CategoryAlreadyExistException e) {
        var message = e.getMessage();

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(message);
    }

    @ExceptionHandler(value = CategoryNotFoundException.class)
    public ResponseEntity<String> handleCategoryNotFound(CategoryNotFoundException e) {
        var message = e.getMessage();

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(message);
    }
}
