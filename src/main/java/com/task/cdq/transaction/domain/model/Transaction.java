package com.task.cdq.transaction.domain.model;

import com.github.f4b6a3.uuid.UuidCreator;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDate;

@Document(collection = "transactions")
@Getter
@SuperBuilder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Transaction extends AbstractEntity {

    private String iban;
    private LocalDate transactionDate;
    private String currency;
    private String category;
    private BigDecimal amount;

    public static Transaction create(String iban, LocalDate transactionDate, String currency, String category, BigDecimal amount) {
        return Transaction.builder()
                .id(UuidCreator.getTimeOrderedEpoch()) // UUID v7
                .iban(iban)
                .transactionDate(transactionDate)
                .currency(currency)
                .category(category)
                .amount(amount)
                .build();
    }
}
