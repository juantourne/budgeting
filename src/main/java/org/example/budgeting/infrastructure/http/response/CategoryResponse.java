package org.example.budgeting.infrastructure.http.response;

import org.example.budgeting.application.output.CategoryOutput;

public record CategoryResponse(Long id, String name) {
    public static CategoryResponse from(CategoryOutput output) {
        return new CategoryResponse(output.id(), output.name());
    }
}
