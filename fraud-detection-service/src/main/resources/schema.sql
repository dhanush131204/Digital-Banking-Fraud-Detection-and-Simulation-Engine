CREATE TABLE IF NOT EXISTS users (
    id SERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    full_name VARCHAR(100),
    email VARCHAR(100),
    phone_number VARCHAR(20)
);

CREATE TABLE IF NOT EXISTS accounts (
    account_number VARCHAR(20) PRIMARY KEY,
    user_id INTEGER REFERENCES users(id),
    balance DECIMAL(15, 2),
    status VARCHAR(20),
    last_location VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS transactions (
    id UUID PRIMARY KEY,
    account_id VARCHAR(20), -- REFERENCES accounts(account_number) -- Relaxed constraint for simulation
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

CREATE TABLE IF NOT EXISTS fraud_alerts (
    id SERIAL PRIMARY KEY,
    transaction_id UUID REFERENCES transactions(id),
    severity VARCHAR(20),
    rule_violated VARCHAR(100),
    alert_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(20)
);
