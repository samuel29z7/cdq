package com.task.cdq.transaction.application.port.in;

import java.io.InputStream;
import java.util.UUID;

public interface ImportTransactionsUseCase {
    /**
     * Imports transactions from the provided input stream.
     * 
     * @param inputStream data stream
     * @param fileName name of the file
     * @return job identifier
     */
    UUID importTransactions(InputStream inputStream, String fileName);
}
