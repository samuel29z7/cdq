package com.task.cdq.transaction.api.controller;

import com.task.cdq.transaction.api.dto.StatisticsResponse;
import com.task.cdq.transaction.application.port.in.GetStatisticsUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/transactions/statistics")
@RequiredArgsConstructor
public class TransactionStatisticsController {

    private final GetStatisticsUseCase getStatisticsUseCase;

    /**
     * Retrieves transaction statistics grouped by a specified field.
     * 
     * @param groupBy the field to group statistics by (e.g., "category", "iban", "month"). Defaults to "category".
     * @return a list of statistics for each group
     */
    @GetMapping
    public ResponseEntity<List<StatisticsResponse>> getStatistics(@RequestParam(defaultValue = "category") String groupBy) {
        List<GetStatisticsUseCase.Statistics> statistics = getStatisticsUseCase.getStatistics(groupBy);
        List<StatisticsResponse> response = statistics.stream()
                .map(s -> new StatisticsResponse(s.groupName(), s.count(), s.totalAmount(), s.averageValue()))
                .toList();
        return ResponseEntity.ok(response);
    }
}
