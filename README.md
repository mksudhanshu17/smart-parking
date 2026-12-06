# Smart Parking Management System

A backend application for managing parking lots, parking slots, and parking reservations using Java and Spring Boot.

## 📌 Project Overview

The **Smart Parking Management System** is a web-based application designed to simplify and digitize traditional parking management.

The backend provides RESTful APIs to manage users, parking lots, parking slots, and bookings. It handles business logic, data validation, database operations, and parking reservation management.

The project follows a layered architecture using Spring Boot, Spring Data JPA, Hibernate, and MySQL.

**Development Status:**
- Backend: Under Development
- Frontend: In Progress (Not Yet Created)

## 🎯 Objectives

- Digitize traditional parking management.
- Provide REST APIs for parking slot management.
- Allow users to book parking slots.
- Manage multiple parking lots and parking slots.
- Track parking slot availability and booking status.
- Prevent conflicting parking reservations.
- Provide centralized administration of parking facilities.

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java | Backend programming language |
| Spring Boot | Backend framework |
| Spring Data JPA | Database operations |
| Hibernate | Object-relational mapping |
| MySQL | Relational database |
| Flyway | Database migration management |
| Maven | Dependency management and build tool |
| Lombok | Reducing boilerplate code |
| Git & GitHub | Version control |

### Planned Frontend

| Technology | Purpose |
|---|---|
| React.js | Frontend development |
| JavaScript | Frontend programming |

## ✨ Backend Features

### User Management
- User registration.
- Retrieve user details.
- Update user information.
- Delete user accounts.
- Manage user roles and account status.

### Admin Management
- Create manager accounts.
- Activate manager accounts.
- Deactivate manager accounts.
- Manage administrative operations.

### Parking Lot Management
- Create and manage parking lots.
- Maintain parking lot information.
- Manage parking lot status.
- Support multiple parking facilities.

### Parking Slot Management
- Add and manage parking slots.
- Assign slot types such as car, bike, and EV.
- Set parking charges per hour.
- Track parking slot availability.
- Organize parking slots floor-wise.

### Booking Management
- Create parking reservations.
- Select parking lots and parking slots.
- Specify booking start and end times.
- Track booking status.
- Prevent conflicting bookings for the same parking slot.
- Manage and cancel reservations.

## 🏗️ Backend Architecture

The backend follows a layered architecture:

1. **Controller Layer:** Handles incoming HTTP requests and returns API responses.
2. **Service Layer:** Contains business logic and application operations.
3. **Repository Layer:** Handles database interactions using Spring Data JPA.
4. **Entity Layer:** Represents database tables and their relationships.
5. **DTO Layer:** Handles request and response data transfer.
6. **Mapper Layer:** Converts entities into DTOs and vice versa.

### Architecture Diagram

```text
             Client / API Request
                     |
                     v
              Controller Layer
                     |
                     v
               Service Layer
                     |
                     v
              Repository Layer
                     |
                     v
                 Hibernate
                     |
                     v
                  MySQL
```

## 🗄️ Database Design

The application uses MySQL as its relational database.

### Main Entities

| Entity | Description |
|---|---|
| User | Stores user account information |
| ParkingLot | Stores parking lot details |
| ParkingSlot | Stores individual parking slot information |
| Booking | Stores parking reservation details |

### Entity Relationships

- A parking lot can contain multiple parking slots.
- A parking slot belongs to a parking lot.
- A user can have multiple bookings.
- A parking lot can be associated with multiple bookings.
- A parking slot can be associated with multiple bookings over time.

### Database Migration

Flyway is used to manage database schema changes through version-controlled SQL migration scripts.

Hibernate schema auto-generation is disabled to keep database schema management under Flyway.

## 📁 Project Structure

```text
Smart-Parking-System/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/system/smartparking/
│       │       ├── admin/
│       │       ├── booking/
│       │       ├── exception/
│       │       ├── parkinglot/
│       │       ├── parkingslot/
│       │       ├── payment/
│       │       └── user/
│       │         
│       │
│       └── resources/
│           ├── db/migration/
│           └── application.properties
│
├── pom.xml
├── README.md
├── HELP.md
└── .gitignore
```

## 🔐 Security

Security implementation is planned for a later development phase.

Planned enhancements:
- Spring Security integration.
- JWT-based authentication.
- Role-based authorization.
- Password encryption.
- Protected REST API endpoints.

## 🖥️ Frontend Development

The frontend is currently in progress and has not yet been created.

React.js is planned for frontend development. Once implemented, it will communicate with the Spring Boot backend through RESTful APIs.

## 🚀 Future Enhancements

- React.js frontend integration.
- Spring Security and JWT authentication.
- Booking history and analytics dashboard.
- Automated parking fee calculation.

## 🎓 Project Information

| Field | Details |
|---|---|
| Project Name | Smart Parking Management System |
| Project Type | College Minor Project |
| Backend | Java, Spring Boot |
| Database | MySQL |
| ORM | Hibernate / Spring Data JPA |
| Migration Tool | Flyway |
| Frontend | React.js (In Progress) |
| Build Tool | Maven |

## 👨‍💻 Contributors


| Name | GitHub Profile |
|---|---|
| Mayank Kumar Sudhanshu | [@mksudhanshu17](https://github.com/mksudhanshu17) |
| Krish Sharma | [@KrishV0](https://github.com/KrishV0) |

## 📄 License

This project is licensed under the [MIT License](LICENSE).

See the [LICENSE](LICENSE) file for details.

## 📚 Documentation

For installation, database configuration, application setup, and execution instructions, refer to [HELP.md](HELP.md).