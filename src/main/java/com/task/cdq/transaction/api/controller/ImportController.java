package com.task.cdq.transaction.api.controller;

import com.task.cdq.transaction.application.port.in.ImportTransactionsUseCase;
import com.task.cdq.transaction.application.exception.TransactionImportException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class ImportController {

    private final ImportTransactionsUseCase importTransactionsUseCase;

    /**
     * Imports a file containing bank transactions.
     * The file is expected to be in a supported format (e.g., CSV).
     * 
     * @param file the multipart file containing transactions
     * @return the UUID of the created import job
     */
    @PostMapping("/import")
    public ResponseEntity<UUID> importFile(@RequestParam("file") MultipartFile file) {
        try {
            UUID jobId = importTransactionsUseCase.importTransactions(file.getInputStream(), file.getOriginalFilename());
            return ResponseEntity.ok(jobId);
        } catch (Exception e) {
            throw new TransactionImportException("Failed to read upload file: " + e.getMessage(), e);
        }
    }
}
