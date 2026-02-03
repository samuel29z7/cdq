package com.task.cdq.transaction.application.port.out;

import java.io.InputStream;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface TransactionFileParser {
    /**
     * Parses the input stream and returns a list of parsed transactions.
     * 
     * @param inputStream the stream to parse
     * @return list of transactions
     */
    List<ParsedTransaction> parse(InputStream inputStream);

    /**
     * Checks if this parser supports the given file format based on the file name.
     * 
     * @param fileName the name of the file
     * @return true if supported
     */
    boolean supports(String fileName);

    /**
     * Record representing a raw transaction parsed from a file.
     */
    record ParsedTransaction(
            String iban,
            LocalDate date,
            String currency,
            String category,
            BigDecimal amount
    ) {}
}
