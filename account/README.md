# Account Service

This is a Spring Boot RESTful service for managing **bank account** entities. It provides endpoints for creating, retrieving, updating, and deleting accounts with optional filtering and pagination support.

## 🧾 Features

- Create a new account
- Retrieve a list of accounts with optional filters (by `iban` and/or `bicSwift`)
- Update account details
- Delete an account
- Pagination and sorting support via Spring Data

## 📦 Technologies Used

- Java 17+
- Spring Boot
- Spring Data JPA
- H2 / MySQL / PostgreSQL (configurable)
- Jakarta Persistence API

---

## 📘 API Endpoints

### `GET /api/accounts`

Retrieve a paginated list of accounts.

**Query Parameters:**
- `iban` (optional): Filter by IBAN
- `bicSwift` (optional): Filter by BIC/SWIFT code
- `page`, `size`, `sort`: For pagination and sorting (Spring Data format)

**Response:** `200 OK`
```json
{
  "content": [
    {
      "accountId": "uuid",
      "iban": "DE1234567890",
      "bicSwift": "ABCDEF123"
    }
  ],
  "totalElements": 1,
  "totalPages": 1,
  "size": 10,
  "number": 0
}
