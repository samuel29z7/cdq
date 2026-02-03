package com.task.cdq.transaction.api.dto;

import java.math.BigDecimal;

public record StatisticsResponse(
        String groupName,
        long count,
        BigDecimal totalAmount,
        BigDecimal averageValue
) {}
