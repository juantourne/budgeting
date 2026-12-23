package org.example.budgeting.domain;

import java.util.List;

public interface CategoryRepository {
    Category save(Category category);
    Category findByName(String name);
    List<Category> findAll();
    boolean existsByName(String name);
}
