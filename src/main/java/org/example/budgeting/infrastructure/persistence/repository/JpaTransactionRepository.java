package org.example.budgeting.infrastructure.persistence.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.example.budgeting.domain.Category;
import org.example.budgeting.domain.Transaction;
import org.example.budgeting.domain.TransactionRepository;
import org.example.budgeting.infrastructure.persistence.entity.CategoryEntity;
import org.example.budgeting.infrastructure.persistence.entity.TransactionEntity;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JpaTransactionRepository implements TransactionRepository {
    private final TransactionEntityRepository transactionRepository;

    @PersistenceContext
    private final EntityManager entityManager;

    public JpaTransactionRepository(TransactionEntityRepository transactionRepository,
                                    EntityManager entityManager) {
        this.transactionRepository = transactionRepository;
        this.entityManager = entityManager;
    }

    @Override
    public Transaction save(Transaction transaction) {
        var entity = TransactionEntity.from(transaction);

        var category = entityManager.getReference(CategoryEntity.class, transaction.getCategory().getId().id());

        entity.setCategory(category);

        return transactionRepository.save(entity).toDomain();
    }

    @Override
    public List<Transaction> findAllByCategory(Category category) {
        return transactionRepository.findAllByCategory(category)
                .stream()
                .map(TransactionEntity::toDomain)
                .toList();
    }
}
