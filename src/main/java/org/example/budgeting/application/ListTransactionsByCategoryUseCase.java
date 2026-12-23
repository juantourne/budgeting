package org.example.budgeting.application;

import org.example.budgeting.application.exception.CategoryNotFoundException;
import org.example.budgeting.application.output.TransactionOutput;
import org.example.budgeting.domain.Category;
import org.example.budgeting.domain.CategoryRepository;
import org.example.budgeting.domain.TransactionRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.List;

/*
* Ideia da Use Case:
* Servidor recebe uma categoria e com base nisso devolve uma lista de transações relacionadas.
*
* */

@Service
public class ListTransactionsByCategoryUseCase {
    private final TransactionRepository transactionRepository;
    private final CategoryRepository categoryRepository;

    public ListTransactionsByCategoryUseCase(TransactionRepository transactionRepository,
                                             CategoryRepository categoryRepository) {
        this.transactionRepository = transactionRepository;
        this.categoryRepository = categoryRepository;
    }

    @Tool(name = "list-transactions-by-category",description = "Liste transações financeiras por categoria")
    public List<TransactionOutput> execute(@ToolParam(description = "Categoria de uma transação") String category) {
        if (!categoryRepository.existsByName(category)) {
            throw new CategoryNotFoundException(category);
        }

        var entityCategory = categoryRepository.findByName(category);

        return transactionRepository.findAllByCategory(entityCategory).stream()
                .map(TransactionOutput::from)
                .toList();
    }
}
