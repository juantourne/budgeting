package org.example.budgeting.infrastructure.persistence.repository;

import org.example.budgeting.infrastructure.persistence.entity.CategoryEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryEntityRepository extends CrudRepository<CategoryEntity, Long> {
    CategoryEntity findByName(String name);
    boolean existsByName(String name);
}
