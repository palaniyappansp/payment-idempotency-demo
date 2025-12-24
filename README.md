# Payment Duplicate Prevention Demo

This is a Spring Boot application that demonstrates how to prevent duplicate payments
using an **Idempotency Key**.

## Tech Stack
- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Lombok
- HTML + CSS (Simple UI)

## Features
- Prevents duplicate payments on multiple clicks
- Uses Idempotency-Key header
- Database-level uniqueness for safety
- Simple UI to simulate rapid clicks
- Logging for request flow tracking

## How It Works
- Client sends payment request with an `Idempotency-Key`
- Backend checks if the key already exists
- If exists → returns previous payment
- If not → processes and saves new payment

## Run Application
1. Configure MySQL in `application.yml`
2. Run Spring Boot application
3. Open UI HTML file in browser
4. Test duplicate clicks safely

## API Endpoint
POST /api/payments?amount=100
Header: Idempotency-Key: unique-key
