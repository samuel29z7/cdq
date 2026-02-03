package com.task.cdq.transaction.infrastructure.db;

import com.task.cdq.transaction.application.port.in.GetStatisticsUseCase;
import com.task.cdq.transaction.application.port.out.TransactionStatisticsProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.GroupOperation;
import org.springframework.stereotype.Component;

import java.util.List;

import static org.springframework.data.mongodb.core.aggregation.Aggregation.*;

@Profile("!test")
@Component
@RequiredArgsConstructor
public class MongoTransactionStatisticsProvider implements TransactionStatisticsProvider {

    private final MongoTemplate mongoTemplate;

    @Override
    public List<GetStatisticsUseCase.Statistics> getStatistics(String groupBy) {
        GroupOperation groupOp = switch (groupBy.toLowerCase()) {
            case "iban" -> group("iban");
            case "month" -> group("month");
            default -> group("category");
        };

        Aggregation aggregation = newAggregation(
                project("amount", "category", "iban")
                        .andExpression("month(transactionDate)").as("month"),
                groupOp
                        .sum("amount").as("totalAmount")
                        .count().as("count")
                        .avg("amount").as("averageValue"),
                project("totalAmount", "count", "averageValue")
                        .and("_id").as("groupName")
        );

        return mongoTemplate.aggregate(aggregation, "transactions", GetStatisticsUseCase.Statistics.class).getMappedResults();
    }
}
