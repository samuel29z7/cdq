# Bank Transaction Import & Statistics API

## Technology Stack
- **Java 21**
- **Spring Boot 4.0.2**
- **MongoDB**
- **Docker & Docker Compose**
- **Lombok & MapStruct**
- **Groovy & Spock (Testing)**

## How to Start
1. Start MongoDB using Docker Compose:
   ```bash
   docker-compose up -d
   ```
2. Build and run the application:
   ```bash
   ./mvnw spring-boot:run
   ```
   *Note: Ensure JAVA_HOME points to JDK 21.*

## API Usage
### 1. Import Transactions
- **Endpoint:** `POST /api/v1/transactions/import`
- **Body:** `multipart/form-data` with `file` (CSV format).
- **Response:** `jobId` (UUID v7).

### 2. Get Statistics
- **Endpoint:** `GET /api/v1/transactions/statistics`
- **Query Param:** `groupBy` (optional, values: `category`, `iban`, `month`. Default: `category`).
- **Response:** List of statistics (groupName, count, totalAmount, averageValue).

## Sample CSV Format
```csv
IBAN,Date,Currency,Category,Amount
PL12345678901234567890123456,2025-01-01,PLN,Food,50.00
```

