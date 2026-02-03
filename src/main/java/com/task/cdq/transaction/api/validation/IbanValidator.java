package com.task.cdq.transaction.api.validation;

import com.task.cdq.transaction.application.port.in.IbanValidationUseCase;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * Validator implementation for {@link ValidIban} annotation.
 * Delegates the actual validation logic to {@link IbanValidationUseCase}.
 */
@Component
@RequiredArgsConstructor
public class IbanValidator implements ConstraintValidator<ValidIban, String> {

    private final IbanValidationUseCase ibanValidationUseCase;

    /**
     * Validates if the given IBAN string is correct.
     * 
     * @param value the IBAN string to validate
     * @param context the validator context
     * @return true if valid, false otherwise
     */
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        return ibanValidationUseCase.isValid(value);
    }
}
