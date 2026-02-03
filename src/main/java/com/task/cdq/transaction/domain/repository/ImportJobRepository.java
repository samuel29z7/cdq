package com.task.cdq.transaction.domain.repository;

import com.task.cdq.transaction.domain.model.ImportJob;

import java.util.Optional;
import java.util.UUID;

public interface ImportJobRepository {
    /**
     * Saves the import job.
     * 
     * @param importJob to save
     * @return saved job
     */
    ImportJob save(ImportJob importJob);

    /**
     * Finds a job by its identifier.
     * 
     * @param id identifier
     * @return optional containing found job or empty
     */
    Optional<ImportJob> findById(UUID id);
}
