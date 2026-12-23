package org.example.budgeting.application.exception;

public class CategoryNotFoundException extends RuntimeException {
    public CategoryNotFoundException(String name) {
        super("Categoria com nome de " + name + " não encontrada.");
    }
}
