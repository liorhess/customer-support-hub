# Customer Support Hub

REST API for support ticket management system.

## Tech Stack

- Spring Boot 3.5.11
- Spring Security + JWT
- MySQL 8
- Swagger (springdoc-openapi)

## How to run

First create the database:

```sql
CREATE DATABASE support_hub_db;
```

Then update your db credentials in `application.properties` and run:

```
./mvnw spring-boot:run
```

App runs on http://localhost:8080

Swagger UI: http://localhost:8080/swagger-ui/index.html

## Roles

There are 3 roles:

- ADMIN - can do everything, create staff users
- AGENT - creates customers and sees their tickets
- CUSTOMER - opens tickets and manages own profile

## Main Endpoints

**Auth:**

- POST /api/auth/login - get JWT token

**Users:**

- POST /api/users/create-customer - agent/admin creates customer
- POST /api/users/create-staff - admin only
- GET /api/users/get-my-profile
- PUT /api/users/update-my-profile
- GET /api/users/get-customers

**Tickets:**

- POST /api/tickets - customer creates ticket
- GET /api/tickets/get-customer-tickets - customer sees own tickets
- GET /api/tickets/get-agent-customers-tickets - agent sees his customers tickets

## Docker

```
./mvnw clean package -DskipTests
docker build -t customer-support-hub .
docker run -p 8080:8080 -e SPRING_DATASOURCE_URL=jdbc:mysql://host.docker.internal:3306/support_hub_db customer-support-hub
```

## Default admin user (also configurable in the application.properties file)

- username: admin
- password: admin123
