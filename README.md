# ATM — Spring Boot

Spring Boot REST ATM simulation with a small browser UI.

## Run
```bash
./start.sh
```
Open http://localhost:8080

## API
POST /api/atm/login
POST /api/atm/deposit
POST /api/atm/withdraw
POST /api/atm/transfer
POST /api/atm/logout
GET /api/atm/account

## Architecture
Browser → REST Controller → ATM Service → Domain → In-memory repository

The application deliberately uses in-memory state so every process starts clean.

## Business rules
- Login creates a customer if absent.
- Withdrawals cannot exceed balance.
- Transfers may exceed balance; the unavailable remainder becomes a debt.
- Deposits settle debts before increasing the customer's balance.
- If the target owes the current customer, a transfer reduces that debt, matching the supplied example.
- Transfer targets must already exist.
- Self-transfers are rejected.
- Money supports at most two decimal places.

## Production considerations
A real banking system would need persistent storage, transactions, authentication/authorization, concurrency controls, audit trails, idempotency, and observability.
