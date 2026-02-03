package com.task.cdq.transaction.application.unit

import com.task.cdq.transaction.application.port.in.GetStatisticsUseCase
import com.task.cdq.transaction.application.port.out.TransactionStatisticsProvider
import com.task.cdq.transaction.application.service.TransactionStatisticsService
import spock.lang.Specification

class TransactionStatisticsServiceTest extends Specification {

    def statisticsProvider = Mock(TransactionStatisticsProvider)
    def service = new TransactionStatisticsService(statisticsProvider)

    def "should return statistics from provider"() {
        given:
        def groupBy = "category"
        def expectedStats = [
                new GetStatisticsUseCase.Statistics("Food", 5, BigDecimal.valueOf(100), BigDecimal.valueOf(20)),
                new GetStatisticsUseCase.Statistics("Rent", 1, BigDecimal.valueOf(1000), BigDecimal.valueOf(1000))
        ]

        when:
        def result = service.getStatistics(groupBy)

        then:
        1 * statisticsProvider.getStatistics(groupBy) >> expectedStats
        result == expectedStats
    }
}
