package org.example.budgeting.application;

import org.example.budgeting.application.exception.CategoryNotFoundException;
import org.example.budgeting.domain.CategoryRepository;
import org.example.budgeting.domain.Transaction;
import org.example.budgeting.domain.TransactionRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

/*
 * Ideia da Use Case:
 * Listar todas as transações de uma determinada categoria que o servidor recebe.
 * Depois somá-las e enviar o valor total.
 *
 * */

@Service
public class ListAndSumAllTransactionsByCategoryUseCase {
    private final TransactionRepository transactionRepository;
    private final CategoryRepository categoryRepository;

    public ListAndSumAllTransactionsByCategoryUseCase(TransactionRepository transactionRepository,
                                                      CategoryRepository categoryRepository) {
        this.transactionRepository = transactionRepository;
        this.categoryRepository = categoryRepository;
    }

    @Tool(name = "list-and-sum-transactions-by-category", description = "Liste transações financeiras por categoria " +
            "e entregue a soma total dessa lista de transações")
    public Double execute(String name) {
        if (!categoryRepository.existsByName(name)) {
            throw new CategoryNotFoundException(name);
        }
        var category = categoryRepository.findByName(name);

        return transactionRepository.findAllByCategory(category).stream()
                .mapToDouble(Transaction::getAmount)
                .sum();
    }
}
