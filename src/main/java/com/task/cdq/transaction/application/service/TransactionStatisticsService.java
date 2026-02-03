package com.task.cdq.transaction.application.service;

import com.task.cdq.transaction.application.port.in.GetStatisticsUseCase;
import com.task.cdq.transaction.application.port.out.TransactionStatisticsProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionStatisticsService implements GetStatisticsUseCase {

    private final TransactionStatisticsProvider statisticsProvider;

    /**
     * Retrieves statistics from the provider for the specified grouping field.
     * 
     * @param groupBy the grouping field name
     * @return a list of statistics
     * @throws IllegalArgumentException if groupBy is null or blank
     */
    @Override
    public List<Statistics> getStatistics(String groupBy) {
        if (groupBy == null || groupBy.isBlank()) {
            throw new IllegalArgumentException("groupBy parameter must not be empty");
        }
        return statisticsProvider.getStatistics(groupBy);
    }
}
