# AssistNow – Enterprise Issue Escalation & Service Desk Management System

AssistNow is a microservices-based issue escalation and service desk management platform designed to simplify complaint handling, assignment, and tracking within an organization.

The system provides role-based access for Customers, Support Agents, and Administrators. It uses JWT authentication, API Gateway routing, and Eureka service discovery to support communication between independent microservices.

## Features

- User registration and login
- JWT-based authentication and authorization
- Role-based access control
- Complaint creation and management
- Assignment of complaints to Support Agents
- Complaint status tracking
- Centralized API Gateway
- Eureka-based service discovery
- Load balancing through Spring Cloud Gateway

## Technology Stack

| Component | Technology |
|---|---|
| Backend | Java, Spring Boot |
| Microservices | Spring Boot |
| API Gateway | Spring Cloud Gateway |
| Service Discovery | Netflix Eureka |
| Database | PostgreSQL |
| ORM | Spring Data JPA, Hibernate |
| Authentication | JWT |
| API Testing | Swagger UI |
| Version Control | Git and GitHub |

## System Architecture

The project consists of the following components:

1. **API Gateway:** Acts as the single entry point for client requests and routes them to the appropriate microservice.
2. **Eureka Server:** Maintains the service registry and enables service discovery.
3. **AuthService:** Handles user registration, login, JWT generation, and user authentication.
4. **ComplaintService:** Handles complaint creation, retrieval, modification, and deletion.
5. **AssignmentService:** Handles complaint assignments to Support Agents.
6. **PostgreSQL:** Stores application data.

## Microservices and Ports

| Service | Port | Responsibility |
|---|---:|---|
| Eureka Server | 8761 | Service discovery |
| API Gateway | 7000 | Request routing |
| AuthService | 7001 | Authentication |
| ComplaintService | 7002 | Complaint management |
| AssignmentService | 7003 | Assignment management |

## User Roles

| Role ID | Role | Responsibilities |
|---|---|---|
| 1 | Customer | Register, log in, and submit complaints |
| 2 | Support Agent | View and handle assigned complaints |
| 3 | Admin | Manage users, complaints, and assignments |

## Application Workflow

1. A user registers or logs into AssistNow.
2. AuthService verifies credentials and generates a JWT token.
3. The client sends requests through the API Gateway.
4. Customers create complaints.
5. ComplaintService stores and manages complaints.
6. Administrators view complaints and assign them to Support Agents.
7. AssignmentService stores assignment details.
8. Support Agents access their assigned work.
9. Complaint progress can be tracked through status updates.

## Running the Project

### Prerequisites

- Java 21
- Maven
- PostgreSQL
- Spring Tool Suite (STS) or another Java IDE
- Git

### Database Configuration

Create a PostgreSQL database named `assistnow_db`.

Configure the database connection in the `application.properties` file of each microservice. Update the database username and password according to your local PostgreSQL configuration. Do not commit passwords, JWT secrets, or other sensitive configuration.

### Starting the Microservices

Start the services in the following order:

1. Eureka Server
2. AuthService
3. ComplaintService
4. AssignmentService
5. API Gateway

### Swagger Documentation

| Service | Swagger URL |
|---|---|
| AuthService | http://localhost:7001/swagger-ui/index.html |
| ComplaintService | http://localhost:7002/swagger-ui/index.html |
| AssignmentService | http://localhost:7003/swagger-ui/index.html |

Eureka Dashboard: http://localhost:8761

## Load Balancing

Spring Cloud Gateway uses service-based routing through Eureka.

Example route: `lb://ComplaintService`

This allows the Gateway to distribute requests across registered instances of ComplaintService when multiple instances are running.

## Project Structure

```text
AssistNow/
├── BackEnd/
│   ├── APIGateway/
│   ├── AuthService/
│   ├── ComplaintService/
│   ├── AssignmentService/
│   └── eureka-server/
└── README.md
```

## Team Collaboration

This project is developed collaboratively using Git and GitHub.

Each team member should:

1. Clone the repository.
2. Create a separate branch for their assigned task.
3. Implement their changes.
4. Commit their work with a meaningful commit message.
5. Push their branch to GitHub.
6. Create a Pull Request for review and merging.

### Example Git Commands

```bash
git clone https://github.com/SDA-XD/AssistNow.git
cd AssistNow
git checkout -b feature/your-task
git add .
git commit -m "Add your feature description"
git push origin feature/your-task
```

## Contribution Guidelines

- Work on your assigned module or feature.
- Use meaningful commit messages.
- Avoid pushing directly to the main branch.
- Test changes before creating a Pull Request.
- Keep the project structure consistent.
- Do not commit database passwords, API secrets, or other sensitive configuration.

## Future Enhancements

- Automated complaint escalation
- Email notifications
- Complaint priority management
- Improved inter-service communication
- Advanced reporting and analytics
- Enhanced monitoring and logging

## Repository

GitHub: https://github.com/SDA-XD/AssistNow
