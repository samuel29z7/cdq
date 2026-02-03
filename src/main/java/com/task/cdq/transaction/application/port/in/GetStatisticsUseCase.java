package com.task.cdq.transaction.application.port.in;

import java.math.BigDecimal;
import java.util.List;

public interface GetStatisticsUseCase {
    /**
     * Retrieves aggregated statistics grouped by the specified field.
     * 
     * @param groupBy the grouping criteria
     * @return list of statistics
     */
    List<Statistics> getStatistics(String groupBy);

    /**
     * DTO for statistics result.
     */
    record Statistics(
            String groupName,
            long count,
            BigDecimal totalAmount,
            BigDecimal averageValue
    ) {}
}
