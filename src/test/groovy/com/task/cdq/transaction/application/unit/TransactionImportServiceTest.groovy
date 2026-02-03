package com.task.cdq.transaction.application.unit

import com.task.cdq.transaction.application.port.in.IbanValidationUseCase
import com.task.cdq.transaction.application.port.out.TransactionFileParser
import com.task.cdq.transaction.application.service.TransactionFileParserProvider
import com.task.cdq.transaction.application.service.TransactionImportService
import com.task.cdq.transaction.domain.ImportJobInMemoryRepository
import com.task.cdq.transaction.domain.TransactionInMemoryRepository
import com.task.cdq.transaction.domain.model.ImportJob
import spock.lang.Specification

import java.time.LocalDate

class TransactionImportServiceTest extends Specification {

    def transactionRepository = new TransactionInMemoryRepository()
    def importJobRepository = new ImportJobInMemoryRepository()
    def fileParser = Mock(TransactionFileParser)
    def parserProvider = new TransactionFileParserProvider([fileParser])
    def ibanValidationUseCase = Mock(IbanValidationUseCase)

    def service = new TransactionImportService(transactionRepository, importJobRepository, parserProvider, ibanValidationUseCase)

    def "should import valid transactions from file"() {
        given:
        ibanValidationUseCase.isValid(_ as String) >> true
        def inputStream = new ByteArrayInputStream("test".bytes)
        def fileName = "test.csv"
        def parsedTransactions = [
                new TransactionFileParser.ParsedTransaction("PL04000000000000000000000000", LocalDate.now(), "PLN", "Food", BigDecimal.TEN),
                new TransactionFileParser.ParsedTransaction("PL04000000000000000000000000", LocalDate.now(), "PLN", "Rent", BigDecimal.valueOf(1000))
        ]

        when:
        def jobId = service.importTransactions(inputStream, fileName)

        then:
        1 * fileParser.supports(fileName) >> true
        1 * fileParser.parse(inputStream) >> parsedTransactions
        jobId != null

        and:
        def job = importJobRepository.findById(jobId).get()
        job.status == ImportJob.ImportStatus.COMPLETED
        job.successCount == 2
        job.errorCount == 0

        and:
        def transactions = transactionRepository.findAll()
        transactions.size() == 2
        transactions.find { it.category == "Food" }.amount == BigDecimal.TEN
    }

    def "should skip invalid transactions"() {
        given:
        ibanValidationUseCase.isValid(null) >> false
        ibanValidationUseCase.isValid("PL04000000000000000000000000") >> true
        def inputStream = new ByteArrayInputStream("test".bytes)
        def fileName = "test.csv"
        def parsedTransactions = [
                new TransactionFileParser.ParsedTransaction(null, LocalDate.now(), "PLN", "Food", BigDecimal.TEN), // Invalid IBAN
                new TransactionFileParser.ParsedTransaction("PL04000000000000000000000000", LocalDate.now(), "PLN", "Rent", BigDecimal.valueOf(1000))
        ]

        when:
        def jobId = service.importTransactions(inputStream, fileName)

        then:
        1 * fileParser.supports(fileName) >> true
        1 * fileParser.parse(inputStream) >> parsedTransactions
        
        and:
        def job = importJobRepository.findById(jobId).get()
        job.successCount == 1
        job.errorCount == 1

        and:
        transactionRepository.findAll().size() == 1
    }
}
