package com.task.cdq.transaction.domain

import com.task.cdq.transaction.domain.model.ImportJob
import com.task.cdq.transaction.domain.repository.ImportJobRepository
import org.springframework.context.annotation.Profile
import org.springframework.stereotype.Component

@Profile("test")
@Component
class ImportJobInMemoryRepository extends AbstractInMemoryRepository<ImportJob, UUID> implements ImportJobRepository {

    @Override
    ImportJob save(ImportJob importJob) {
        return super.save(importJob)
    }

    @Override
    Optional<ImportJob> findById(UUID id) {
        return super.findById(id)
    }
}
