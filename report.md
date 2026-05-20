# Project Report: Microservices Refactoring and Containerization

## Executive Summary
This report summarizes the implementation phases for a Spring Boot microservices project. The project evolved from an initial exploration of two basic services into a robust, standardized stack comprising five distinct microservices, with containerization artifacts prepared for deployment via Docker Desktop.

---

## Phase 1: Clean and Improve Existing Services
Our initial task involved standardizing the existing `menu-service` and `order-service`.

**Key Achievements:**
- **Refactored Architecture:** Standardized both microservices to strictly follow the Controller-Service-Repository layers.
- **DTO Implementation:** Applied the Data Transfer Object (DTO) pattern globally (e.g., `MenuItemDto`). This separated database entities from our REST API payloads, ensuring endpoints return clean, decoupled JSON objects.
- **Constraint Compliance:** Based on project specifications, SLF4J loggers were replaced with simple `System.out.println` trace statements. 
- **Testing Integrity:** Addressed a local build failure by upgrading deprecated test methods in JUnit.
- Maven was used locally alongside `openjdk-17-jdk` to successfully compile and test both services.

---

## Phase 2: Build Remaining Microservices
To fulfill the assignment's bound context requirements, three additional microservices were scaffolded.

**Key Achievements:**
- Created **`user-service`** (Port 8083), **`payment-service`** (Port 8084), and **`delivery-service`** (Port 8085).
- **Mock REST Boundaries:** Each service was designed with basic Mock-REST responses utilizing DTOs and `System.out.println` traceability. 
- **Synchronous Communication Verification:** Evaluated synchronous REST interactions. Specifically, `order-service` successfully leveraged `RestTemplate` to validate menu availability against `menu-service` before processing orders. 
- All five local microservices were tested concurrently on bare-metal and proven to boot and return valid JSON responses to `curl` requests.

---

## Phase 3: Containerization & Deployment
The goal of this phase was to deploy the applications using Docker. We targeted both `menu-service` and `order-service` for dual-containerization.

**Key Achievements:**
- Designed efficient **Dockerfiles** for both `menu-service` and `order-service` using the `eclipse-temurin:17-jdk-alpine` lightweight base image.
- Orchestrated the deployment stack using **`docker-compose.yml`** created in the repository root. This ensures that:
  - Both services are spun up together.
  - Proper intra-container environment configurations are securely injected (i.e. `MENU_SERVICE_URL=http://menu-service:8081/api/menu` passed to the `order-service`).
  - Network bridging and container boot prioritization are coordinated using `depends_on`.
- Successful Maven artifact packaging (`mvn clean package -DskipTests`) generated the exact `.jar` files targeted in the Dockerfile `COPY` directives.

### `menu-service/Dockerfile` Snippet:
```dockerfile
FROM eclipse-temurin:17-jdk-alpine
VOLUME /tmp
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
```

### `docker-compose.yml` Configuration:
```yaml
version: '3.8'
services:
  menu-service:
    build:
      context: ./menu-service
      dockerfile: Dockerfile
    ports:
      - "8081:8081"
      
  order-service:
    build:
      context: ./order-service
      dockerfile: Dockerfile
    ports:
      - "8082:8082"
    environment:
      - MENU_SERVICE_URL=http://menu-service:8081/api/menu
      - SPRING_PROFILES_ACTIVE=default
    depends_on:
      - menu-service
```

## Next Steps / Pending Actions (Post-Docker Setup)
All structural requirements and artifacts have been correctly provisioned:
1. **Pending Docker Engine Launch**: Install or enable Docker Desktop on the host system natively.
2. Execute `docker compose build` followed by `docker compose up -d` in the root directory.
3. Validate `localhost:8081/api/menu` and `localhost:8082/api/order` work correctly through the container ports. 
