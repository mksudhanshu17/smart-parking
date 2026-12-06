# Help & Installation Guide

This document explains how to configure, install, and run the Smart Parking Management System backend locally.

## 1. Prerequisites

Install the following tools before starting:

| Software | Purpose |
|---|---|
| Java JDK 17 or compatible project-supported version | Backend execution |
| Maven | Build and dependency management |
| MySQL Server | Database |
| Git | Version control |
| IntelliJ IDEA / VS Code | Development environment |
| Postman | API testing |

## 2. Clone the Repository

Clone the project from GitHub:

```bash
git clone https://github.com/mksudhanshu17/smart-parking.git
```

Navigate to the project directory:

```bash
cd Smart-Parking-System
```

## 3. Database Configuration

### Create MySQL Database

Open MySQL Workbench or MySQL command line and execute:

```sql
CREATE DATABASE smart_parking;
```

### Configure Database Credentials

Open:

`src/main/resources/application.properties`

Configure the following properties:

```properties
spring.application.name=Smart-Parking-System

spring.datasource.url=jdbc:mysql://localhost:3306/smart_parking
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=true
```

Replace the username and password with your local MySQL credentials.

**Important:** Never commit actual database passwords or other secrets to a public GitHub repository.

## 4. Database Migration Using Flyway

This project uses Flyway to manage database schema changes.

Migration scripts are located in:

```text
src/main/resources/db/migration/
```

Migration naming convention:

```text
V1__create_users_table.sql
V2__create_parking_lots_table.sql
V3__create_parking_slots_table.sql
V4__create_bookings_table.sql
V5__create_payments_table.sql
```

Flyway executes pending migrations automatically when the Spring Boot application starts, provided Flyway is correctly configured.

Hibernate schema auto-generation is disabled:

```properties
spring.jpa.hibernate.ddl-auto=none
```

This ensures that schema changes are managed through migration scripts.

## 5. Build the Project

From the project root directory, execute:

```bash
mvn clean install
```

This command compiles the application, runs tests, and packages the project.

To skip tests during packaging:

```bash
mvn clean install -DskipTests
```

## 6. Run the Spring Boot Backend

Execute:

```bash
mvn spring-boot:run
```

Alternatively, run the main Spring Boot application class from your IDE.

The application will start on port `8080` by default, unless configured otherwise.

## 7. Test REST APIs

Use Postman or another API testing tool to test the backend endpoints.

For example:

```text
http://localhost:8080
```

Use the actual controller mappings defined in the project when sending requests.

Check the response status codes and response bodies to verify API functionality.

## 8. Common Issues and Solutions

### MySQL Connection Failure

**Possible causes:**
- MySQL server is not running.
- Incorrect database username or password.
- Incorrect database name.
- Incorrect database URL or port.

**Solution:** Verify MySQL is running and check the datasource configuration.

### Flyway Migration Failure

**Possible causes:**
- Incorrect migration file naming.
- SQL syntax errors.
- Database connection issues.
- Inconsistent migration history.

**Solution:** Check the application logs and verify the migration scripts.

### Port Already in Use

If port 8080 is already occupied, configure another port:

```properties
server.port=8081
```

### Maven Build Failure

Try:

```bash
mvn clean
mvn install
```

Also verify that the configured Java version is compatible with the project.

## 9. Development Status

- Backend: Under Development.
- Frontend: In Progress (Not Yet Created).
- Security: Planned for a later development phase.

## 10. Additional Notes

- Ensure MySQL is running before starting the backend.
- Do not manually create tables that are already managed by Flyway migrations.
- Keep migration scripts version-controlled.
- Do not commit passwords or sensitive configuration.
- Test API endpoints after implementing or modifying backend functionality.

For project features, architecture, and technology information, refer to [README.md](README.md).