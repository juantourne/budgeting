package org.example.budgeting.application.input;

import org.example.budgeting.domain.Category;
import org.springframework.ai.tool.annotation.ToolParam;

public record PersistTransactionInput(@ToolParam(description = "Descrição de gasto") String description,
                                      @ToolParam(description = "Valor do gasto, em centavos") long amount,
                                      @ToolParam(description = "Categoria do gasto") String category) {
}
