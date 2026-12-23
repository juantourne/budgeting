package org.example.budgeting.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.budgeting.domain.Category;
import org.example.budgeting.domain.CategoryId;

@Entity(name = "category")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(nullable = false, unique = true)
    String name;

    public CategoryEntity(String name) {
        this.name = name;
    }

    public static CategoryEntity from(Category category) {
        return new CategoryEntity(
                category.getName()
        );
    }

    public Category toDomain() {
        return new Category(
                new CategoryId(this.getId()),
                this.getName()
        );
    }
}
