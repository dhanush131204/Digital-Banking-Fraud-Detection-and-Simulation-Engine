# Security Architecture

## 1. Authentication & Authorization
- **Protocol:** OAuth2 with OpenID Connect (OIDC).
- **Token:** JWT (JSON Web Tokens) signed with RS256.
- **Role-Based Access Control (RBAC):**
  - `ROLE_USER`: Can view own transactions.
  - `ROLE_ADMIN`: Can configure rules and view all data.
  - `ROLE_ANALYST`: Can view dashboard and alerts.
- **Implementation:** Spring Security 6.

## 2. Data Security
- **Data at Rest:** PII (Personally Identifiable Information) encryption in PostgreSQL (simulated or using `pgcrypto`).
- **Data in Transit:** TLS 1.2+ for all REST API calls.

## 3. API Security
- **Rate Limiting:** Implemented in Spring Cloud Gateway (Redis RateLimiter) to prevent DDoS.
- **Input Validation:** Strict validation on all incoming JSON payloads to prevent Injection attacks.
- **CORS:** Restricted to trusted frontend domains.

## 4. Audit Logging
- Every administrative action (changing rules, resolving alerts) is logged to an immutable audit table.
- Logs include: `timestamp`, `actorId`, `action`, `resourceId`, `oldValue`, `newValue`.

## 5. Dependency Scanning
- Use OWASP Dependency Check plugin in Maven to detect vulnerable libraries.
