# FSAD End Exam - Spring Boot Delivery API

This project implements the required operations on a `Delivery` entity using Spring Boot, JPA, `POST`, and `DELETE`.

## Package Structure

`com.klef.fsad.exam`

- `model` -> `Delivery`
- `repository` -> `DeliveryRepository`
- `service` -> `DeliveryService`, `DeliveryServiceImpl`
- `controller` -> `DeliveryController`, `GlobalExceptionHandler`

## Database

- Database Name: `fsadendexam`
- Configured in `src/main/resources/application.properties`

## Prerequisites

1. Java 17
2. Maven
3. MySQL running on `localhost:3306`
4. Create database:

```sql
CREATE DATABASE fsadendexam;
```

If your MySQL username/password differs, update:

`src/main/resources/application.properties`

Set:

- `spring.datasource.username`
- `spring.datasource.password`

## Run in Spring Tools (STS)

1. Open STS
2. `File -> Import -> Existing Maven Projects`
3. Select this project folder
4. Wait for Maven dependencies to download
5. Run `FsadEndExamApplication` as `Spring Boot App`

## API Endpoints (Postman)

Base URL:

`http://localhost:8080/api/deliveries`

### 1) Add Delivery (POST)

- Method: `POST`
- URL: `http://localhost:8080/api/deliveries`
- Headers: `Content-Type: application/json`
- Body:

```json
{
  "deliveryId": 101,
  "name": "Ravi Kumar",
  "date": "2026-05-02",
  "status": "OUT_FOR_DELIVERY",
  "address": "Madhapur, Hyderabad",
  "phoneNumber": "9876543210"
}
```

Note: `deliveryId` must be given manually and cannot be null.

### 2) Get All Deliveries (GET)

- Method: `GET`
- URL: `http://localhost:8080/api/deliveries`

### 3) Get Delivery By ID (GET)

- Method: `GET`
- URL: `http://localhost:8080/api/deliveries/101`

### 4) Delete Delivery (DELETE)

- Method: `DELETE`
- URL: `http://localhost:8080/api/deliveries/101`
