# ATM — Spring Boot Full Stack Assignment

A simple ATM simulation built with Java 21 and Spring Boot.

The application provides a RESTful backend implementing the required ATM operations, together with a lightweight browser-based interface for interacting with the system.

## Features

The application supports:

- Customer login
- Automatic customer creation on first login
- Deposits
- Withdrawals
- Transfers between customers
- Partial transfers when the sender has insufficient funds
- Debt tracking between customers
- Automatic debt repayment when the debtor deposits money
- Logout
- Input validation
- Global exception handling
- Unit tests for core business logic
- Clean in-memory state for every application invocation

## Technology Stack

- Java 21
- Spring Boot
- Spring Web
- Spring Validation
- Maven
- JUnit 5
- HTML / CSS / JavaScript
- In-memory data storage

No external database is required.

## Prerequisites

The assignment environment requires:

- Java 21 or later
- A terminal / command line

The project includes the Maven Wrapper, so Maven does not need to be installed separately.

Verify Java:

```bash
java -version