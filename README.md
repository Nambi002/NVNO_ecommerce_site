# NVNO

An enterprise-style **E-commerce Microservices** application built with Java 21 and Spring Boot.
It is a multi-seller marketplace where customers browse and buy products, sellers manage
listings, and the platform handles payment, stock, invoices, delivery and reporting.

This project is built step by step as a learning project that follows real software-company practices.

## Tech Stack (introduced progressively)
Java 21, Spring Boot, PostgreSQL, Flyway, Spring Security (JWT), Kafka, Redis,
Docker, GitHub Actions, AWS, Kubernetes, Spring AI.

## Services
| Service | Port | Status |
|---|---|---|
| user-service | 8081 | In progress |

## Repository Structure
```
nvno/
├── docs/        project documentation
└── services/    one folder per microservice
```

## Run user-service
```bash
cd services/user-service
mvn spring-boot:run
```
Check: http://localhost:8081/api/v1/users/ping

## Documentation
- [Business overview](docs/01-business-overview.md)
- [Architecture](docs/02-architecture.md)

## Git Workflow
- `main` is always stable.
- Work happens on `feature/ECOM-<number>-<short-name>` branches.
- Merge to `main` through a Pull Request.
- Commit format: `ECOM-<number>: short description`
