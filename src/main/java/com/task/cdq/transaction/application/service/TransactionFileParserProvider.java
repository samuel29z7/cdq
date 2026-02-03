package com.task.cdq.transaction.application.service;

import com.task.cdq.transaction.application.exception.TransactionImportException;
import com.task.cdq.transaction.application.port.out.TransactionFileParser;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Provider responsible for selecting the appropriate {@link TransactionFileParser} 
 * based on the file name/format.
 */
@Component
@RequiredArgsConstructor
public class TransactionFileParserProvider {

    private final List<TransactionFileParser> fileParsers;

    /**
     * Finds a parser that supports the given file name.
     * 
     * @param fileName name of the file to parse
     * @return supported parser
     * @throws TransactionImportException if no parser is found
     */
    public TransactionFileParser getParser(String fileName) {
        return fileParsers.stream()
                .filter(parser -> parser.supports(fileName))
                .findFirst()
                .orElseThrow(() -> new TransactionImportException("No parser found for file: " + fileName));
    }
}
