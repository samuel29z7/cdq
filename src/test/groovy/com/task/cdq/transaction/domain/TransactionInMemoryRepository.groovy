package com.task.cdq.transaction.domain

import com.task.cdq.transaction.domain.model.Transaction
import com.task.cdq.transaction.domain.repository.TransactionRepository
import org.springframework.context.annotation.Profile
import org.springframework.stereotype.Component

@Profile("test")
@Component
class TransactionInMemoryRepository extends AbstractInMemoryRepository<Transaction, UUID> implements TransactionRepository {

    @Override
    <S extends Transaction> List<S> saveAll(Iterable<S> transactions) {
        return super.saveAll(transactions)
    }

    @Override
    Optional<Transaction> findById(UUID id) {
        return super.findById(id)
    }

    @Override
    List<Transaction> findAll() {
        return super.findAll()
    }
}
