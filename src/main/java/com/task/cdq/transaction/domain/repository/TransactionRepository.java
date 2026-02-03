package com.task.cdq.transaction.domain.repository;

import com.task.cdq.transaction.domain.model.Transaction;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TransactionRepository {
    /**
     * Saves all given entities.
     * 
     * @param entities to save
     * @param <S> entity type
     * @return saved entities
     */
    <S extends Transaction> List<S> saveAll(Iterable<S> entities);

    /**
     * Retrieves all transactions.
     * 
     * @return list of transactions
     */
    List<Transaction> findAll();

    /**
     * Finds a transaction by its identifier.
     * 
     * @param id identifier
     * @return optional containing found transaction or empty
     */
    Optional<Transaction> findById(UUID id);
}
