package org.example.budgeting.application.output;

import org.example.budgeting.domain.Category;
import org.example.budgeting.domain.Transaction;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record TransactionOutput(String id,
                                String description,
                                Category category,
                                double value) {
    public static TransactionOutput from(Transaction transaction) {
        return new TransactionOutput(
            transaction.getId().id().toString(),
            transaction.getDescription(),
            transaction.getCategory(),
            BigDecimal.valueOf(transaction.getAmount()).setScale(2, RoundingMode.HALF_UP).doubleValue()
        );
    }
}
