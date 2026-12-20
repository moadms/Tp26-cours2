# TP 26 : Microservice observable & résilient (MySQL + Actuator + Profiles + Wait Strategy + Resilience4j + Multi-instances)

> **Cours :** Architecture Microservices : Conception, Déploiement et Orchestration  
> **Auteur :** Moad Moussaoui

## Architecture
- `pricing-service` (`8081`) : expose `/api/prices/{bookId}` + `/actuator/health`
- `book-service` (profil `dev` H2 ou `prod` MySQL, 3 instances Docker `8083`, `8084`, `8085`) : utilise **Resilience4j** (`@CircuitBreaker`, `@Retry`) avec fallback lorsque `pricing-service` est indisponible.
- `docker-compose.yml` : MySQL + healthchecks + wait strategy (`condition: service_healthy`).

## Lancement
```powershell
mvn test
docker compose up -d --build
```
