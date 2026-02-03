package com.task.cdq.transaction.infrastructure.db.repository;

import com.task.cdq.transaction.domain.model.Transaction;
import com.task.cdq.transaction.domain.repository.TransactionRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Profile("!test")
@Repository
public interface MongoTransactionRepository extends TransactionRepository, MongoRepository<Transaction, UUID> {
}
