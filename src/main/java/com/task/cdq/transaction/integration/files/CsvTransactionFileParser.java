package com.task.cdq.transaction.integration.files;

import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import com.task.cdq.transaction.application.port.out.TransactionFileParser;
import com.task.cdq.transaction.application.exception.TransactionImportException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Component
public class CsvTransactionFileParser implements TransactionFileParser {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

    @Override
    public boolean supports(String fileName) {
        return fileName != null && fileName.toLowerCase().endsWith(".csv");
    }

    @Override
    public List<ParsedTransaction> parse(InputStream inputStream) {
        List<ParsedTransaction> transactions = new ArrayList<>();
        try (CSVReader reader = new CSVReaderBuilder(new InputStreamReader(inputStream))
                .withSkipLines(1) // Skip header
                .build()) {
            String[] line;
            while ((line = reader.readNext()) != null) {
                if (line.length < 5) continue;
                try {
                    transactions.add(new ParsedTransaction(
                            line[0], // IBAN
                            LocalDate.parse(line[1], DATE_FORMATTER), // Date
                            line[2], // Currency
                            line[3], // Category
                            new BigDecimal(line[4]) // Amount
                    ));
                } catch (Exception e) {
                    log.warn("Error parsing CSV line: {}", (Object) line, e);
                }
            }
        } catch (Exception e) {
            log.error("Failed to parse CSV file", e);
            throw new TransactionImportException("CSV parsing failed: " + e.getMessage(), e);
        }
        return transactions;
    }
}
