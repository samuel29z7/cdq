package com.task.cdq.transaction.application.port.in;

public interface IbanValidationUseCase {
    /**
     * Validates IBAN string.
     * 
     * @param iban the IBAN to validate
     * @return true if valid
     */
    boolean isValid(String iban);
}
