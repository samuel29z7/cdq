package com.task.cdq.transaction.application.service;

import com.task.cdq.transaction.application.port.in.IbanValidationUseCase;
import com.task.cdq.transaction.application.port.in.ImportTransactionsUseCase;
import com.task.cdq.transaction.application.port.out.TransactionFileParser;
import com.task.cdq.transaction.application.exception.TransactionImportException;
import com.task.cdq.transaction.domain.model.ImportJob;
import com.task.cdq.transaction.domain.model.Transaction;
import com.task.cdq.transaction.domain.repository.ImportJobRepository;
import com.task.cdq.transaction.domain.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Stream;

@Slf4j
@Service
@RequiredArgsConstructor
public class TransactionImportService implements ImportTransactionsUseCase {

    private final TransactionRepository transactionRepository;
    private final ImportJobRepository importJobRepository;
    private final TransactionFileParserProvider parserProvider;
    private final IbanValidationUseCase ibanValidationUseCase;

    /**
     * Executes the import of transactions from the provided input stream.
     * Selects appropriate parser, validates each record, and saves valid transactions.
     * 
     * @param inputStream the stream containing transaction data
     * @param fileName the name of the file (used to determine the format)
     * @return the UUID of the resulting import job
     */
    @Override
    @Transactional
    public UUID importTransactions(InputStream inputStream, String fileName) {
        ImportJob job = ImportJob.create();
        importJobRepository.save(job);

        TransactionFileParser fileParser = parserProvider.getParser(fileName);

        log.info("Starting import job {} for file {} using {}", job.getId(), fileName, fileParser.getClass().getSimpleName());

        try {
            List<TransactionFileParser.ParsedTransaction> parsedTransactions = fileParser.parse(inputStream);
            List<Transaction> validTransactions = new ArrayList<>();
            int errorCount = 0;

            for (TransactionFileParser.ParsedTransaction parsed : parsedTransactions) {
                if (isValid(parsed)) {
                    validTransactions.add(Transaction.create(
                            parsed.iban(),
                            parsed.date(),
                            parsed.currency(),
                            parsed.category(),
                            parsed.amount()
                    ));
                } else {
                    log.error("Invalid transaction record in file {}: {}", fileName, parsed);
                    errorCount++;
                }
            }

            transactionRepository.saveAll(validTransactions);
            job.complete(validTransactions.size(), errorCount);
            importJobRepository.save(job);
            log.info("Import job {} finished. Success: {}, Errors: {}", job.getId(), validTransactions.size(), errorCount);
            return job.getId();
        } catch (Exception e) {
            log.error("Import job {} failed", job.getId(), e);
            job.fail();
            importJobRepository.save(job);
            throw new TransactionImportException("Import failed: " + e.getMessage(), e);
        }
    }

    private boolean isValid(TransactionFileParser.ParsedTransaction parsed) {
        return Stream.of(parsed.iban(), parsed.date(), parsed.amount(), parsed.currency())
                .allMatch(Objects::nonNull)
                && ibanValidationUseCase.isValid(parsed.iban());
    }
}
