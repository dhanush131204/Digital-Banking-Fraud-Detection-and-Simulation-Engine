# Digital Banking Fraud Detection & Simulation Engine

## Overview
A comprehensive, 100% Java-based system designed to simulate banking transactions, detect fraudulent activities in real-time using rule-based logic and Machine Learning, and provide a secure dashboard for monitoring and analytics.

## Technology Stack
- **Core:** Java 17+, Spring Boot 3.x
- **Microservices:** Spring Cloud (Gateway, Eureka/Consul)
- **Database:** PostgreSQL (Transactional), Redis (Caching)
- **Messaging:** Apache Kafka
- **ML/AI:** Deeplearning4j, Weka
- **Frontend:** Thymeleaf + Bootstrap / Spring MVC
- **Build:** Maven

## Modules
1. **Transaction Simulation Engine**: Generates synthetic transaction data.
2. **Anomaly Detection Core**: Rule engine (Drools/Custom) and ML-based fraud scoring.
3. **Dashboard & Monitoring Hub**: Visualization of fraud trends.
4. **Transaction API Gateway**: Entry point for all transactions.
5. **ML Plug-in & Analytics**: Model training and evaluation.

## Getting Started
1. Run `mvn clean install` to build all modules.
2. Start the infrastructure (PostgreSQL, Redis, Kafka) using `docker-compose up`.
3. Start the services in the following order:
   - API Gateway
   - Fraud Detection Service
   - Dashboard Service
   - Simulation Service

## License
MIT License
