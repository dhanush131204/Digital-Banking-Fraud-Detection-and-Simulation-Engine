# Fraud Detection Rules & Logic

## 1. Static Rule-Based Logic (Drools / Java Logic)

These rules are deterministic and applied immediately upon transaction ingestion.

### Rule 1: High-Value Transaction
- **Condition:** `Transaction Amount > $10,000`
- **Action:** FLAG for manual review.
- **Severity:** MEDIUM

### Rule 2: Rapid Velocity (Burst)
- **Condition:** > 5 transactions from the same `accountId` within 1 minute.
- **Action:** REJECT (Potential Bot/Script attack).
- **Severity:** CRITICAL

### Rule 3: Geo-Location Mismatch (Impossible Travel)
- **Condition:** Current transaction location distance from `lastLocation` > 500 miles AND time difference < 2 hours.
- **Action:** REJECT.
- **Severity:** CRITICAL

### Rule 4: Dormant Account Activation
- **Condition:** Account inactive for > 6 months makes a transaction > $100.
- **Action:** FLAG.
- **Severity:** HIGH

## 2. Machine Learning Based Logic

These models provide a probabilistic score (0.0 to 1.0).

### Model 1: Anomaly Detection (Isolation Forest / Autoencoder)
- **Input Features:** Amount, Time of Day, Merchant Category code, Distance from home.
- **Logic:** If reconstruction error > threshold, consider anomalous.

### Model 2: Risk Scoring (Logistic Regression)
- **Output:** Risk Score (0.0 - 1.0)
- **Usage:**
  - Score < 0.5: ALLOW
  - Score 0.5 - 0.8: STEP-UP AUTH (Simulated) / FLAG
  - Score > 0.8: BLOCK

## Scoring Aggregation
The final decision is a weighted sum of Static Rules + ML Score.
- **Critical Static Rule Violated:** Immediate REJECT.
- **ML Score > 0.8:** REJECT.
- **Else:** APPROVE.
