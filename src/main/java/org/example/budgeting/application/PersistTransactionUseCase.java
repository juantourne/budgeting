package org.example.budgeting.application;

import org.example.budgeting.application.exception.CategoryNotFoundException;
import org.example.budgeting.application.input.PersistTransactionInput;
import org.example.budgeting.application.output.TransactionOutput;
import org.example.budgeting.domain.CategoryRepository;
import org.example.budgeting.domain.Transaction;
import org.example.budgeting.domain.TransactionRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

/*
 * Ideia da Use Case:
 * Persistir transações no banco de dados MySQL.
 *
 * */

@Service
public class PersistTransactionUseCase {
    private final TransactionRepository transactionRepository;
    private final CategoryRepository categoryRepository;

    public PersistTransactionUseCase(TransactionRepository transactionRepository,
                                     CategoryRepository categoryRepository) {
        this.transactionRepository = transactionRepository;
        this.categoryRepository = categoryRepository;
    }

    @Tool(name = "persist-transaction" ,description = "Persiste uma nova transação financeira")
    public TransactionOutput execute(PersistTransactionInput input) {
        if (!categoryRepository.existsByName(input.category())) {
            throw new CategoryNotFoundException(input.category());
        }
        var category = categoryRepository.findByName(input.category());

        var transaction = transactionRepository.save(new Transaction(input.description(),  input.amount(), category));

        return TransactionOutput.from(transaction);
    }
}
