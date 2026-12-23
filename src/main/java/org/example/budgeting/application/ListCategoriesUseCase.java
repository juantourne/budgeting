package org.example.budgeting.application;

import org.example.budgeting.application.output.CategoryOutput;
import org.example.budgeting.domain.CategoryRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListCategoriesUseCase {
    private final CategoryRepository categoryRepository;

    public ListCategoriesUseCase(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Tool(name = "list-categories-existant", description = "Lista as categorias já cadastradas no banco.")
    public List<CategoryOutput> execute() {
        return categoryRepository.findAll().stream().map(CategoryOutput::from).toList();
    }
}
