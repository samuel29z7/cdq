package com.task.cdq.transaction.application.exception;

public class TransactionImportException extends DomainException {
    public TransactionImportException(String message) {
        super(message);
    }

    public TransactionImportException(String message, Throwable cause) {
        super(message, cause);
    }
}
