package org.example.budgeting.application.output;

import org.example.budgeting.domain.Category;

public record CategoryOutput(Long id,
                             String name) {
    public static CategoryOutput from(Category category) {
        return new CategoryOutput(
          category.getId().id(),
          category.getName()
        );
    }
}
