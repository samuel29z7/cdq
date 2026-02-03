package com.task.cdq.transaction.api.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

/**
 * Annotation for validating IBAN (International Bank Account Number) strings.
 * Used primarily in the API layer for structural and checksum validation (Modulo 97).
 */
@Documented
@Constraint(validatedBy = IbanValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidIban {
    String message() default "Invalid IBAN number";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
