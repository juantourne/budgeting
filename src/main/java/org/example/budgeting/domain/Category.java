package org.example.budgeting.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Category {
    CategoryId id;

    String name;

    public Category(String name) {
        this.name = name;
    }
}
