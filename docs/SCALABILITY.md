# Scalability and Performance Strategy

## 1. Event-Driven Architecture (EDA)
- **Decoupling:** Using Apache Kafka decouples the *Transaction Ingestion* from *Fraud Analysis*.
- **Benefit:** The Gateway can accept thousands of TPS without waiting for the heavy analysis logic to complete (Async processing).

## 2. Caching Strategy
- **Redis:** Used for:
  - Storing user profiles / historical aggregates (clean usage for "Velocity" checks).
  - Caching frequent fraud rules.
  - Storing Rate Limiting counters.
- **Benefit:** Reduces load on the primary PostgreSQL database for high-frequency reads.

## 3. Database Optimization
- **Indexing:** Indexes on `accountId`, `timestamp`, and `status`.
- **Partitioning:** (Future) Partition `transactions` table by range (Date) to keep active dataset small.

## 4. Horizontal Scaling
- **Microservices:** Each service (`fraud-detection`, `api-gateway`) is stateless and containerized (Docker).
- **Orchestration:** Can be deployed to Kubernetes (K8s) with Horizontal Pod Autoscalers (HPA) based on CPU/Memory or Kafka Lag.

## 5. Performance Metrics
- **Throughput Target:** 1000+ Transactions Per Second (TPS).
- **Latency Target:**
  - API Response: < 100ms
  - End-to-end Processing (Ingest -> Alert): < 2 seconds.
