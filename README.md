# Pathology Backend Module

A Spring Boot 3 REST API for Pathology Management.

## Tech Stack
- **Framework:** Java 17, Spring Boot 3.2
- **Data Access:** Spring Data JPA, Hibernate
- **Database:** MySQL
- **Tools:** Maven, Lombok, ModelMapper

## Setup Instructions

### 1. Database Setup
Ensure you have MySQL installed and running on your machine.
Run the following command to create the database:
```sql
CREATE DATABASE IF NOT EXISTS pathology_db;
```
*(The application connects to `localhost:3306` with username `root` and password `root`)*

### 2. Running the Application
1. Open a terminal in this directory.
2. Run the application using the Maven Wrapper:
```bash
.\mvnw.cmd spring-boot:run
```
3. The server will start on port `8081`. 

### 3. API Documentation
Once running, you can view the interactive Swagger documentation at:
`http://localhost:8081/swagger-ui.html`
