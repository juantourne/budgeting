package org.example.budgeting.infrastructure.persistence.repository;

import org.example.budgeting.domain.Category;
import org.example.budgeting.domain.CategoryRepository;
import org.example.budgeting.infrastructure.persistence.entity.CategoryEntity;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.StreamSupport;

@Repository
public class JpaCategoryRepository implements CategoryRepository {
    private final CategoryEntityRepository categoryRepository;

    public JpaCategoryRepository(CategoryEntityRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Category save(Category category) {
        return categoryRepository.save(CategoryEntity.from(category)).toDomain();
    }

    @Override
    public Category findByName(String name) {
        var entity = categoryRepository.findByName(name);

        return entity.toDomain();
    }

    @Override
    public List<Category> findAll() {
        var iterable = categoryRepository.findAll();

        return StreamSupport.stream(iterable.spliterator(), false).map(CategoryEntity::toDomain)
                .toList();
    }

    @Override
    public boolean existsByName(String name) {
        return categoryRepository.existsByName(name);
    }
}
