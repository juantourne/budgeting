package org.example.budgeting.infrastructure.http.response;

import org.example.budgeting.application.output.TransactionOutput;
import org.example.budgeting.domain.Category;

import java.math.BigDecimal;

public record TransactionResponse(String id,
                                  String description,
                                  Category category,
                                  double amount) {
    public static TransactionResponse from(TransactionOutput output) {
        return new TransactionResponse(output.id() ,output.description(), output.category(), output.value());
    }
}
