package com.task.cdq;

import com.task.cdq.transaction.domain.repository.TransactionRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@ActiveProfiles("test")
@SpringBootTest
class CdqApplicationTests {

  @Autowired
  private TransactionRepository transactionRepository;

  @Test
  void contextLoads() {
    Assertions.assertNotNull(transactionRepository);
    Assertions.assertTrue(transactionRepository.getClass().getSimpleName().contains("InMemory"));
  }

}
