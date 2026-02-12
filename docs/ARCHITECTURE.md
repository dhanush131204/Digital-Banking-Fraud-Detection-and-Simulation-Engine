# High-Level System Architecture

## Architecture Diagram (Mermaid)

```mermaid
graph TD
    User([User / External System]) -->|REST API| Gateway[API Gateway (Spring Cloud)]
    
    subgraph "Core Services"
        Gateway -->|Route| Simulation[Transaction Simulation Engine]
        Gateway -->|Route| Dashboard[Dashboard & Monitoring Hub]
        Gateway -->|Ingest| Common[Common Data Layer]
    end
    
    subgraph "Event Backbone"
        Simulation -->|Publish Transaction| Kafka{Apache Kafka}
    end
    
    subgraph "Processing Layer"
        Kafka -->|Consume| Detector[Anomaly Detection Core]
        Detector -->|Enrich| ML[ML Plugin & Analytics]
        Detector -->|Risk Score| Redis[(Redis Cache)]
        Detector -->|Persist| DB[(PostgreSQL)]
    end
    
    subgraph "Presentation Layer"
        Dashboard -->|Fetch Data| DB
        Dashboard -->|Real-time Alerts| Redis
    end
```

## Module Descriptions

### 1. Transaction Simulation Engine
- **Responsibility:** Generates high-volume synthetic banking transactions based on configured profiles (Normal, Fraudulent).
- **Key Components:**
  - `ScenarioGenerator`: Strategy pattern for different fraud scenarios (Burst, Geo-mismatch).
  - `Scheduler`: Spring `@Scheduled` tasks to trigger batches.
- **Tech:** Java 17, Spring Boot, Faker libraries.

### 2. Anomaly Detection Core
- **Responsibility:** Real-time analysis of transactions.
- **Key Components:**
  - `RuleEngine`: Executes static business rules (e.g., amount > threshold).
  - `MLScorer`: Calls ML models for probabilistic scoring.
  - `RiskAssessor`: Aggregates scores and determines `APPROVE`, `REJECT`, or `FLAG`.
- **Tech:** Spring Boot, Kafka Streams (optional) or Listener, Redis.

### 3. Dashboard & Monitoring Hub
- **Responsibility:** Visualization for Fraud Analysts.
- **Key Components:**
  - `AlertController`: SSE/WebSockets for real-time alerts.
  - `ReportingService`: Aggregates stats for charts.
- **Tech:** Spring MVC, Thymeleaf, Chart.js, Bootstrap.

### 4. Transaction API Gateway
- **Responsibility:** Unified entry point, security (JWT, Rate Limiting), and Routing.
- **Tech:** Spring Cloud Gateway, Spring Security.

### 5. ML Plug-in & Analytics
- **Responsibility:** Hosting and training ML models.
- **Key Components:**
  - `ModelLoader`: Loads serialized models (DL4J/Weka).
  - `TrainingPipeline`: Exports data from DB to CSV/ARFF for training.
- **Tech:** Deeplearning4j, Weka, Java ML.

## Microservices Design Pattern
- **Decomposition:** by Business Capability.
- **Communication:** Async (Kafka) for high throughput, Sync (REST/Feign) for heavy reads.
- **Resilience:** Circuit Breakers (Resilience4j) on Gateway and inter-service calls.
