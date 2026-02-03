package com.task.cdq.transaction.application.port.out;

import com.task.cdq.transaction.application.port.in.GetStatisticsUseCase;

import java.util.List;

public interface TransactionStatisticsProvider {
    /**
     * Retrieves aggregated statistics from the data source.
     * 
     * @param groupBy grouping field
     * @return list of statistics
     */
    List<GetStatisticsUseCase.Statistics> getStatistics(String groupBy);
}
