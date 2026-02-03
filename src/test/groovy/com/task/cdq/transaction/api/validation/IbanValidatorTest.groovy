package com.task.cdq.transaction.api.validation

import com.task.cdq.transaction.application.port.in.IbanValidationUseCase
import jakarta.validation.ConstraintValidatorContext
import spock.lang.Specification
import spock.lang.Unroll

class IbanValidatorTest extends Specification {

    def ibanValidationUseCase = Mock(IbanValidationUseCase)
    def validator = new IbanValidator(ibanValidationUseCase)
    def context = Mock(ConstraintValidatorContext)

    @Unroll
    def "should validate IBAN: #iban is #expected"() {
        given:
        ibanValidationUseCase.isValid(iban) >> expected

        expect:
        validator.isValid(iban, context) == expected

        where:
        iban                             | expected
        "PL04000000000000000000000000"   | true
        "PL12345678901234567890123456"   | false // Invalid checksum
        ""                               | false
        null                             | false
        "INVALID"                        | false
    }
}
