# Agile Documentation

## Scrum Process
- **Sprints:** 2 Weeks.
- **Roles:** Product Owner, Scrum Master, Dev Team.

## Epics & User Stories

### Epic 1: Core Core Infrastructure
- **Story 1.1:** Setup Maven Multi-module project.
- **Story 1.2:** Configure Docker Compose for Postgres, Redis, Kafka.

### Epic 2: Transaction Simulation
- **Story 2.1:** Implement Random Data Generator (Faker).
- **Story 2.2:** Create Schedule for automatic generation.

### Epic 3: Fraud Detection Logic
- **Story 3.1:** Implement "Burst" rule using Redis counters.
- **Story 3.2:** Implement "High Value" static rule.
- **Story 3.3:** Integrate simple ML model (e.g., Random Forest via Weka).

### Epic 4: Dashboard
- **Story 4.1:** Build Spring MVC Controller for Alerts.
- **Story 4.2:** Design Thymeleaf HTML templates.

### Epic 5: Security & API Gateway
- **Story 5.1:** Configure Spring Cloud Gateway.
- **Story 5.2:** Secure endpoints with JWT.

## Definition of Done (DoD)
- Code compiles.
- Unit tests passed (>80% coverage).
- Documentation updated.
- Docker container builds successfully.
