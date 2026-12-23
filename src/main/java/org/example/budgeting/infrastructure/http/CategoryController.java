package org.example.budgeting.infrastructure.http;

import org.example.budgeting.application.ListCategoriesUseCase;
import org.example.budgeting.application.PersistCategoryUseCase;
import org.example.budgeting.infrastructure.http.response.CategoryResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {
    private final PersistCategoryUseCase persistCategoryUseCase;
    private final ListCategoriesUseCase listCategoriesUseCase;

    public CategoryController(PersistCategoryUseCase persistCategoryUseCase,
                              ListCategoriesUseCase listCategoriesUseCase) {
        this.persistCategoryUseCase = persistCategoryUseCase;
        this.listCategoriesUseCase = listCategoriesUseCase;
    }

    @PostMapping
    public CategoryResponse createCategory(@RequestParam("name") String name) {
        var category = persistCategoryUseCase.execute(name);

        System.out.println("nome recebido: " + name);

        return CategoryResponse.from(category);
    }

    @GetMapping
    public List<CategoryResponse> getCategories() {
        return listCategoriesUseCase.execute().stream()
                .map(CategoryResponse::from)
                .toList();
    }
}
