package org.example.budgeting.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.budgeting.domain.Category;
import org.example.budgeting.domain.Transaction;
import org.example.budgeting.domain.TransactionId;

import java.util.UUID;

@Entity(name = "transaction")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionEntity {
    @Id
    private UUID id;

    private String description;

    private long amount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private CategoryEntity category;

    public static TransactionEntity from(Transaction transaction) {
        return new TransactionEntity(
          transaction.getId().id(),
          transaction.getDescription(),
          transaction.getAmount(),
          null
        );
    }

    public Transaction toDomain() {
        return new Transaction(
            new TransactionId(this.id),
            this.description,
            this.amount,
            this.category.toDomain()
        );
    }
}
