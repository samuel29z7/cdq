package com.task.cdq.transaction.infrastructure

import com.task.cdq.transaction.application.port.in.GetStatisticsUseCase
import com.task.cdq.transaction.application.port.out.TransactionStatisticsProvider
import com.task.cdq.transaction.domain.TransactionInMemoryRepository
import org.springframework.context.annotation.Profile
import org.springframework.stereotype.Component

import java.math.RoundingMode

@Profile("test")
@Component
class InMemoryTransactionStatisticsProvider implements TransactionStatisticsProvider {

    private final TransactionInMemoryRepository repository

    InMemoryTransactionStatisticsProvider(TransactionInMemoryRepository repository) {
        this.repository = repository
    }

    @Override
    List<GetStatisticsUseCase.Statistics> getStatistics(String groupBy) {
        def transactions = repository.findAll()
        
        def grouped = transactions.groupBy { transaction ->
            switch (groupBy.toLowerCase()) {
                case "iban": return transaction.iban
                case "month": return transaction.transactionDate.monthValue.toString()
                default: return transaction.category
            }
        }

        return grouped.collect { String groupName, List list ->
            BigDecimal totalAmount = (list.collect { it.amount }.sum() ?: BigDecimal.ZERO) as BigDecimal
            long count = list.size()
            BigDecimal averageValue = count > 0 ? totalAmount.divide(BigDecimal.valueOf(count), 2, RoundingMode.HALF_UP) : BigDecimal.ZERO

            return new GetStatisticsUseCase.Statistics(
                groupName,
                count,
                totalAmount,
                averageValue
            )
        }
    }
}
