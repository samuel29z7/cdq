package com.task.cdq.transaction.domain.model;

import com.github.f4b6a3.uuid.UuidCreator;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "import_jobs")
@Getter
@SuperBuilder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ImportJob extends AbstractEntity {

    private ImportStatus status;
    private int successCount;
    private int errorCount;

    @CreatedDate
    private Instant createdAt;

    public static ImportJob create() {
        return ImportJob.builder()
                .id(UuidCreator.getTimeOrderedEpoch())
                .status(ImportStatus.PENDING)
                .createdAt(Instant.now())
                .build();
    }

    public void complete(int successCount, int errorCount) {
        this.status = ImportStatus.COMPLETED;
        this.successCount = successCount;
        this.errorCount = errorCount;
    }

    public void fail() {
        this.status = ImportStatus.FAILED;
    }

    public enum ImportStatus {
        PENDING, PROCESSING, COMPLETED, FAILED
    }
}
