# Database Schema (ER Model)

## Entities

### 1. Transaction
Records the details of every banking transaction.
- `id` (UUID, PK)
- `accountId` (String, Index)
- `amount` (BigDecimal)
- `currency` (String)
- `timestamp` (DateTime)
- `type` (Enum: TRANSFER, WITHDRAWAL, DEPOSIT, PAYMENT)
- `merchantId` (String, nullable)
- `geoLocation` (String: "Lat,Lon")
- `ipAddress` (String)
- `deviceId` (String)
- `status` (Enum: PENDING, APPROVED, REJECTED, FLAGGED)
- `riskScore` (Double)

### 2. Account
Represents a bank account.
- `accountNumber` (String, PK)
- `userId` (Long, FK)
- `balance` (BigDecimal)
- `status` (Enum: ACTIVE, FROZEN, CLOSED)
- `averageTransactionAmount` (BigDecimal) - Pre-calculated for rules.
- `lastLocation` (String)

### 3. User
The customer.
- `id` (Long, PK)
- `username` (String)
- `fullName` (String)
- `email` (String)
- `phoneNumber` (String)

### 4. FraudRule
Configurable rules for the engine.
- `id` (Long, PK)
- `ruleName` (String)
- `description` (String)
- `threshold` (Double)
- `isActive` (Boolean)
- `action` (Enum: FLAG, REJECT)

### 5. FraudAlert
Generated when a transaction is flagged.
- `id` (Long, PK)
- `transactionId` (UUID, FK)
- `severity` (Enum: LOW, MEDIUM, CRITICAL)
- `ruleViolated` (String)
- `timestamp` (DateTime)
- `status` (Enum: NEW, INVESTIGATING, RESOLVED)

## Relationships
- `User` 1 -- * `Account`
- `Account` 1 -- * `Transaction`
- `Transaction` 1 -- 0..1 `FraudAlert`

## SQL DDL (PostgreSQL Compatible)

```sql
CREATE TABLE users (
    id SERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    full_name VARCHAR(100),
    email VARCHAR(100),
    phone_number VARCHAR(20)
);

CREATE TABLE accounts (
    account_number VARCHAR(20) PRIMARY KEY,
    user_id INTEGER REFERENCES users(id),
    balance DECIMAL(15, 2),
    status VARCHAR(20),
    last_location VARCHAR(50)
);

CREATE TABLE transactions (
    id UUID PRIMARY KEY,
    account_id VARCHAR(20) REFERENCES accounts(account_number),
    amount DECIMAL(15, 2) NOT NULL,
    currency VARCHAR(3),
    transaction_timestamp TIMESTAMP NOT NULL,
    type VARCHAR(20),
    geo_location VARCHAR(50),
    ip_address VARCHAR(45),
    device_id VARCHAR(100),
    status VARCHAR(20),
    risk_score DECIMAL(5, 4)
);

CREATE TABLE fraud_alerts (
    id SERIAL PRIMARY KEY,
    transaction_id UUID REFERENCES transactions(id),
    severity VARCHAR(20),
    rule_violated VARCHAR(100),
    alert_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(20)
);
```
