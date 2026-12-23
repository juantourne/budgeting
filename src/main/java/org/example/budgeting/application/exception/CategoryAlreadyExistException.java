package org.example.budgeting.application.exception;

public class CategoryAlreadyExistException extends RuntimeException {
    public CategoryAlreadyExistException(String category) {
        super("Categoria com nome " + category + " já existe.");
    }
}
