# REST API Documentation

## Base URL
`http://localhost:8080/api/v1`

## Authentication
All endpoints require a Bearer Token (JWT).
Header: `Authorization: Bearer <token>`

## Endpoints

### 1. Transaction Gateway

#### Submit a Transaction
**POST** `/transactions`
- **Body:**
  ```json
  {
    "accountId": "1234567890",
    "amount": 500.00,
    "currency": "USD",
    "type": "PAYMENT",
    "merchantId": "M-9999",
    "geoLocation": "40.7128,-74.0060",
    "ipAddress": "192.168.1.1",
    "deviceId": "device-uuid-123"
  }
  ```
- **Response:** `202 Accepted`
  ```json
  {
    "transactionId": "uuid-...",
    "status": "PROCESSING"
  }
  ```

### 2. Simulation Engine

#### Trigger Simulation
**POST** `/simulation/start`
- **Body:**
  ```json
  {
    "scenario": "HIGH_VALUE_BURST",
    "count": 100,
    "intervalMs": 50
  }
  ```
- **Response:** `200 OK`

#### Stop Simulation
**POST** `/simulation/stop`

### 3. Dashboard / Monitoring

#### Get Fraud Statistics
**GET** `/dashboard/stats?date=2024-10-27`
- **Response:**
  ```json
  {
    "totalTransactions": 1500,
    "fraudulentTransactions": 23,
    "totalBlockedAmount": 45000.00
  }
  ```

#### Get Recent Alerts
**GET** `/dashboard/alerts?limit=10`
- **Response:** `[Array of FraudAlert objects]`

### 4. Rule Management

#### Add/Update Rule
**POST** `/rules`
- **Body:**
  ```json
  {
      "ruleName": "Large Cross-Border Transfer",
      "threshold": 10000.00,
      "action": "FLAG"
  }
  ```
