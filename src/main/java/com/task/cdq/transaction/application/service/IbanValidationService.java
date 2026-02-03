package com.task.cdq.transaction.application.service;

import com.task.cdq.transaction.application.port.in.IbanValidationUseCase;
import com.task.cdq.transaction.domain.model.Iban;
import org.springframework.stereotype.Service;

@Service
public class IbanValidationService implements IbanValidationUseCase {
    /**
     * Validates IBAN using the domain model's logic.
     * 
     * @param iban the IBAN string to validate
     * @return true if valid, false otherwise
     */
    @Override
    public boolean isValid(String iban) {
        return Iban.isValid(iban);
    }
}
