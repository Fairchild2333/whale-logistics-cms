# Whale Logistics - Container Management System (CMS)

> End-to-end sea freight container lifecycle management — real-time visibility, exception handling, and operational workflow automation.

**English** | [中文](./README_zh.md) | [Project Requirements](<./106 - Container Management System (CMS) - Real-time container visibility, exception management, and operational workflow platform.md>)

## Overview

Whale Logistics CMS is a modern web application designed to replace legacy ERP-based, email-driven container coordination processes. It delivers a fully digitalised workflow covering the entire container journey — from initial registration through to empty dehire.

The system comprises two connected experiences:

1. **Internal Workflow System** — Used by transport coordinators to manage container lifecycles, handle exceptions, and oversee delivery scheduling.
2. **Customer Portal** — Enables customers to view container statuses, select preferred delivery dates, and receive automated notifications.

## Architecture

```
                                    ┌──────────────┐
                                    │    Nginx     │
                                    │ (Static SPA) │
                                    └──────┬───────┘
                                           │
                                    ┌──────▼───────┐
                                    │  API Gateway  │
                                    │ (Spring Cloud │
                                    │   Gateway)    │
                                    └──────┬───────┘
                                           │
                    ┌──────────────────────┼──────────────────────┐
                    │                      │                      │
             ┌──────▼──────┐       ┌──────▼──────┐       ┌──────▼──────┐
             │  Container   │       │  Customer    │       │ Notification │
             │  Service     │       │  Service     │       │  Service     │
             │ (Core WF)    │       │ (Portal)     │       │ (Email/Push) │
             └──────┬───────┘       └──────┬───────┘       └──────┬───────┘
                    │                      │                      │
                    │               ┌──────▼──────┐       ┌──────▼──────┐
                    │               │  Delivery    │       │  AI Parser   │
                    │               │  Service     │       │  Service     │
                    │               │ (Scheduling) │       │ (Python /    │
                    │               └──────┬───────┘       │  FastAPI)    │
                    │                      │               └──────┬───────┘
                    │                      │                      │
        ┌───────────┴──────────────────────┴──────────────────────┘
        │
   ┌────▼─────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐
   │  MySQL    │  │  Redis   │  │ RabbitMQ │  │    ES    │  │  Nacos   │
   │ (Primary) │  │(Cache/Lock)│ │ (MQ)     │  │ (Search) │  │(Registry)│
   └──────────┘  └──────────┘  └──────────┘  └──────────┘  └──────────┘
```

## Tech Stack

### Backend — Microservices Cluster (Java)

| Technology | Version | Purpose |
|---|---|---|
| **Java** | 17 | Primary language |
| **Spring Boot** | 3.x | Microservice foundation framework |
| **Spring Cloud** | 2022.x | Distributed systems toolkit |
| **Spring Cloud Gateway** | — | API gateway — unified routing, authentication, and rate limiting |
| **Nacos** | 2.x | Service discovery + configuration centre; centralised multi-environment config management |
| **Sentinel** | 1.8.x | Traffic control & circuit breaking; protects core services during vessel arrival surges |
| **MyBatis Plus** | 3.5.x | ORM framework — streamlined CRUD, pagination, and code generation |
| **MySQL** | 8.0 | Relational database for primary data storage |
| **Spring Security + JWT** | — | Authentication & authorisation; RBAC for internal users vs customers |
| **Seata** | 1.7.x (AT mode) | Distributed transactions ensuring cross-database consistency |
| **Swagger / Knife4j** | — | Auto-generated API documentation |

### AI Auxiliary Service (Python)

| Technology | Purpose |
|---|---|
| **FastAPI** | Lightweight microservice framework for the AI parser |
| **Python 3.11+** | Development language for the email parsing service |
| **Rule engine / Simple classifier** | Parses confirmation emails and extracts key fields (prototype level) |

### Middleware

| Technology | Business Scenario |
|---|---|
| **RabbitMQ** | (1) Async container status update events (2) Automated email notification dispatch — ensures reliable delivery of shipment delay alerts (3) Round-robin email task allocation with load balancing |
| **Redis** | (1) Hot data caching (carrier info, customer code mappings) (2) Distributed lock — prevents overbooking when multiple customers compete for the same delivery date (3) Search term and status statistics caching |
| **ElasticSearch** | When container records reach six-figure volumes, enables complex multi-criteria filtering (customer code, container number, detention risk status) as a performant replacement for slow SQL queries |
| **Seata (AT mode)** | When a container status transitions to "Dehired", the core workflow database and the detention billing database must be updated atomically — Seata guarantees distributed consistency |

### Frontend — React SPA

| Technology | Version | Purpose |
|---|---|---|
| **React** | 18.x | Frontend framework |
| **React Router** | v6 | SPA routing |
| **Redux** | — | Global state management (logged-in coordinator info, exception container counts, etc.) |
| **Ant Design** | 5.x | Enterprise UI component library — container lists, status filters, paginated tables |
| **Axios** | — | HTTP request layer with unified interceptors, token injection, and error handling |
| **Fetch API** | — | Large file uploads (bulk container report imports) with chunked transfer + resumable upload |
| **React.lazy + Suspense** | — | Route-level lazy loading for optimised initial page load |
| **Vite** | 5.x | Frontend build tool |
| **TypeScript** | 6.x | Static type safety and compile-time verification |
| **Vitest & RTL** | — | Unit and component testing library with JSDOM environment |

### Deployment & Operations

| Technology | Purpose |
|---|---|
| **Docker** | Containerised deployment for all microservices, databases, and middleware |
| **Docker Compose** | Unified full-stack service orchestration and infrastructure management |
| **Nginx** | Static asset serving + reverse proxy for the React SPA |
| **GitHub Actions** | Automated CI pipeline (type checking, linting, unit testing, Docker validation) |

## Service Breakdown

```
whale-logistics-cms/
├── whale-gateway/              # API Gateway service
├── whale-auth/                 # Authentication & authorisation (JWT + RBAC)
├── whale-container/            # Core container workflow service
├── whale-customer/             # Customer management + portal service
├── whale-delivery/             # Delivery scheduling + carrier negotiation
├── whale-notification/         # Notification service (email + in-app)
├── whale-detention/            # Detention fee calculation + free day management
├── whale-ai-parser/            # AI email parsing service (Python / FastAPI)
├── whale-common/               # Shared module (utilities, DTOs, exception definitions)
├── whale-frontend/             # React frontend project
└── docker/                     # Docker Compose orchestration files
```

## Backend Layered Architecture

Each microservice follows the classic **Controller → Service → Mapper → Entity** four-layer pattern:

```
┌─────────────────────────────────────────────────────────────────┐
│  Controller    Receives HTTP requests, validates parameters,    │
│                delegates to Service layer                       │
│                                  ↓                              │
│  Service       Core business logic, transaction management,     │
│  (Interface    calls to other services via Feign               │
│   + Impl)                        ↓                              │
│  Mapper        MyBatis Plus data access interface               │
│                (extends BaseMapper<T>)                          │
│                                  ↓                              │
│  Entity        Database table mapping (one class per table)     │
└─────────────────────────────────────────────────────────────────┘
```

Additionally, **DTO** (Data Transfer Object) and **VO** (View Object) are used to decouple the API layer from the persistence layer.

Taking `whale-container` as an example, the full package structure is:

```
whale-container/src/main/java/com/whale/container/
├── WhaleContainerApplication.java        # Spring Boot entry point
├── controller/
│   └── ContainerController.java          # REST endpoints
├── service/
│   ├── ContainerService.java             # Service interface
│   └── impl/
│       └── ContainerServiceImpl.java     # Business logic implementation
├── mapper/
│   └── ContainerMapper.java              # MyBatis Plus BaseMapper<Container>
├── entity/
│   └── Container.java                    # Maps to t_container table
└── dto/
    ├── ContainerQueryDTO.java            # Inbound query parameters
    └── ContainerVO.java                  # Outbound view object for frontend
```

All services share the same layered structure. The `whale-common` module houses cross-cutting concerns such as the unified `Result<T>` response wrapper, `ResultCode` enum, `BusinessException`, and `GlobalExceptionHandler`.

## Core Business Modules

### 1. Container Lifecycle Workflow (Core Workflow Engine)

Container state transitions:

```
Newly Registered → On Water → Near/At Wharf → Delivery Scheduled
    → Delivery Confirmed → At Site → Ready for Collection
    → Empty Collected → Dehired
```

Each container maintains a workflow timeline recording its current state, next required action, and associated documents/notes.

### 2. Data Ingestion & Record Creation

- Bulk import of "newly registered container reports" with automatic record generation
- Storage of key milestone events (wharf discharge/availability, dehire confirmations, etc.)
- Recipient routing: automatic notification dispatch via customer code lookup against a mapping table

### 3. Customer Portal & Communication

- Customers view container status and notifications
- Select preferred delivery date or choose "schedule for me"
- Automatic "date unavailable" prompts with re-selection options when a provider declines
- Site profile constraints (opening hours / capacity) limit selectable date ranges

### 4. Delivery Scheduling Loop (Provider Negotiation)

- Request delivery date from transport provider and capture response:
  - Possible → mark as Pencilled
  - Not Possible → notify customer + propose alternate date selection
- Two days prior to pencilled date: automated confirmation request and status update

### 5. Detention / Free Day Logic

- Retrieve free days from contract logic (or fallback rules) and calculate detention start dates
- Notify customer of the availability window and detention start date, prompting timely date selection

### 6. Automation Touchpoints (Prototype Level)

- Automated email notifications (send + receive)
- AI email parsing: rule-based / classifier parsing of confirmation messages (FastAPI service)
- RPA placeholder flows: e.g. duty entry charge payment approvals (>$50k threshold simulation)

### 7. Auditability & Operational Control

- RBAC role-based access: internal coordinators vs customers
- Audit log of all key workflow actions (date requests, confirmations, notifications sent, status changes)
- Export / report view for coordinators (container list, status, detention risk, upcoming deliveries)

## Database Design (Core Tables)

```
┌─────────────────────┐     ┌─────────────────────┐
│    t_container       │     │  t_container_event   │
│─────────────────────│     │─────────────────────│
│ id                   │     │ id                   │
│ container_no         │◄────│ container_id         │
│ customer_code        │     │ event_type           │
│ current_status       │     │ event_time           │
│ shipping_line        │     │ description          │
│ vessel_name          │     │ operator_id          │
│ eta                  │     └─────────────────────┘
│ free_days            │
│ detention_start_date │     ┌─────────────────────┐
│ delivery_date        │     │  t_notification      │
│ created_at           │     │─────────────────────│
│ updated_at           │     │ id                   │
└─────────────────────┘     │ container_id         │
                             │ recipient_id         │
┌─────────────────────┐     │ type                 │
│    t_user            │     │ channel (email/portal)│
│─────────────────────│     │ status               │
│ id                   │     │ sent_at              │
│ username             │     └─────────────────────┘
│ password_hash        │
│ role (COORDINATOR/   │     ┌─────────────────────┐
│       CUSTOMER)      │     │  t_delivery_schedule │
│ customer_code        │     │─────────────────────│
│ email                │     │ id                   │
│ phone                │     │ container_id         │
│ created_at           │     │ requested_date       │
└─────────────────────┘     │ provider_response    │
                             │ customer_preference  │
┌─────────────────────┐     │ status (PENCILLED/   │
│  t_audit_log         │     │   CONFIRMED/REJECTED)│
│─────────────────────│     │ confirmed_at         │
│ id                   │     └─────────────────────┘
│ user_id              │
│ action               │     ┌─────────────────────┐
│ target_type          │     │  t_site_profile      │
│ target_id            │     │─────────────────────│
│ detail (JSON)        │     │ id                   │
│ ip_address           │     │ customer_code        │
│ created_at           │     │ opening_hours        │
└─────────────────────┘     │ capacity             │
                             │ address              │
                             │ contact_info         │
                             └─────────────────────┘
```

## Getting Started

### Prerequisites

- JDK 17+
- Node.js 18+ & npm / pnpm
- Docker & Docker Compose
- Python 3.11+ (AI service)
- Maven 3.8+
- IDE: IntelliJ IDEA (backend) / VS Code (frontend)

### Quick Start (Unified Docker Compose Orchestration)

To build and start the entire stack (including infrastructure, databases, AI email parser, all Java microservices, and the Nginx-hosted frontend) with a single command:

```bash
# 1. Clone the repository
git clone <repo-url>
cd whale-logistics-cms

# 2. Build and start all services in detached mode
docker-compose up -d --build

# 3. Verify that all containers are running successfully
docker-compose ps
```

*Note: When running via Docker Compose, the frontend is accessible at http://localhost (port 80).*

### Alternative: Local Development Startup (Manual Mode)

If you wish to run and debug individual components locally:

1. **Start infrastructure only** (MySQL, Redis, RabbitMQ, ES, Nacos, Seata):
   ```bash
   docker-compose -f docker/docker-compose-infra.yml up -d
   ```

2. **Start backend microservices** (from the repository root):
   ```bash
   cd whale-gateway && mvn spring-boot:run &
   cd whale-auth && mvn spring-boot:run &
   cd whale-container && mvn spring-boot:run &
   cd whale-customer && mvn spring-boot:run &
   cd whale-delivery && mvn spring-boot:run &
   cd whale-notification && mvn spring-boot:run &
   cd whale-detention && mvn spring-boot:run &
   ```

3. **Start AI email parser** (Python 3.11+):
   ```bash
   cd whale-ai-parser
   pip install -r requirements.txt
   uvicorn main:app --host 0.0.0.0 --port 8090 &
   ```

4. **Start frontend** (React SPA):
   ```bash
   cd whale-frontend
   npm install
   npm run dev
   ```
   *Note: In manual mode, the frontend is accessible at http://localhost:5173.*

### Service URLs

| Service | Manual Development URL | Docker Compose URL |
|---|---|---|
| **Frontend (React SPA)** | http://localhost:5173 | http://localhost |
| **API Gateway** | http://localhost:8080 | http://localhost:8080 |
| **Nacos Console** | http://localhost:8848/nacos | http://localhost:8848/nacos |
| **RabbitMQ Management** | http://localhost:15672 | http://localhost:15672 |
| **Kibana (ElasticSearch)** | http://localhost:5601 | http://localhost:5601 |
| **AI Parser Docs** | http://localhost:8090/docs | http://localhost:8090/docs |

---

## Testing & CI/CD

Quality assurance is automated across both backend and frontend layers, integrated with a GitHub Actions workflow.

### Running Tests Locally

#### Backend Tests (Java)
Run the full backend test suite using Maven:
```bash
mvn clean verify
```

#### Frontend Tests (React & TypeScript)
Run TypeScript compiler check and unit/component tests:
```bash
cd whale-frontend
npm run typecheck    # Runs compiler check (tsc --noEmit)
npm run test         # Runs Vitest tests once (for CI validation)
npm run test:watch   # Runs Vitest in watch mode for development
```

#### Running Tests inside Docker (No Local Dependencies Required)
If you do not have JDK, Maven, or Node installed on your host machine, you can execute the test suites inside isolated Docker containers:

* **Backend Tests**:
  ```powershell
  # Run from the repository root to execute all Java unit tests
  docker run --rm -v "${PWD}:/workspace" -v "${env:USERPROFILE}\.m2:/root/.m2" -w /workspace maven:3.9-eclipse-temurin-17-alpine mvn clean test
  ```

* **Frontend Tests**:
  ```powershell
  # Run from the repository root to check TypeScript types and run Vitest tests
  docker run --rm -v "${PWD}/whale-frontend:/app" -w /app node:18-alpine sh -c "npm install && npm run typecheck && npm test"
  ```


### CI/CD Pipeline

The project includes a GitHub Actions configuration at [.github/workflows/ci.yml](file:///.github/workflows/ci.yml) that is automatically triggered on `push` and `pull_request` events to the `main` and `develop` branches.

It executes the following validation jobs:
1. **Backend Build & Test**: Sets up JDK 17, caches Maven dependencies, compiles, and runs JUnit test suites.
2. **Frontend Quality Gates**: Sets up Node 18, performs compile-time TypeScript type verification, runs Vitest unit tests, and compiles the production build.
3. **Docker Build Verification**: Confirms that all Docker images (frontend, Python AI service, Java microservices) build successfully.

---

## Team Allocation (Reference)

| Member | Responsibilities |
|---|---|
| **Member A** | whale-gateway, whale-auth, whale-container, whale-delivery, whale-detention, database design |
| **Member B** | whale-customer, whale-notification, whale-ai-parser (Python), whale-frontend, Docker orchestration |

> Allocation is flexible and adjusts based on progress. The shared module (whale-common) is developed collaboratively.

## Development Conventions

- **Code Style**: Alibaba Java Coding Guidelines
- **Branching**: Git Flow (`main` / `develop` / `feature-xxx` / `hotfix-xxx`)
- **Commit Messages**: Conventional prefixes — `feat:`, `fix:`, `docs:`, `refactor:`, `chore:`
- **API Standard**: RESTful design with a unified response body `{ code, message, data }`
- **Database Conventions**: Table prefix `t_`, snake_case column names, logical deletion via `is_deleted`

## Authors

| Name | Role |
|---|---|
| **Zizhen Liu (Lance)** | Repository Owner |
| **Zefan Cao (Van)** | Co-developer |

## Licence

MIT Licence
