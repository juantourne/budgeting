package org.example.budgeting.application;

import org.example.budgeting.application.exception.CategoryAlreadyExistException;
import org.example.budgeting.application.output.CategoryOutput;
import org.example.budgeting.domain.Category;
import org.example.budgeting.domain.CategoryRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

@Service
public class PersistCategoryUseCase {
    CategoryRepository categoryRepository;

    public PersistCategoryUseCase(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Tool(name = "persist-category", description = "Persiste uma nova categoria para as transações.")
    public CategoryOutput execute(@ToolParam(description = "Nome da categoria. Todas as letras devem ser maiúsculas e em inglês " +
            "e não devem ser necessariamente específicas, podendo abranger várias transações diferentes. " +
            "Exemplos: PHARMA, GROCERIES, CINEMA, GAMES") String name) {
        if (categoryRepository.existsByName(name)) {
            throw new CategoryAlreadyExistException(name);
        }

        var category = categoryRepository.save(new Category(name));

        return CategoryOutput.from(category);
    }
}
