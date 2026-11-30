# ContentHub — Backend for a Content Subscription Service

Coursework for the discipline "Design and Development of Server-Side Parts of Internet Resources".
MIREA — Russian Technological University, program 09.03.04 "Software Engineering".

## About the Project

A subscription service for fitness courses (muscle gain / fat loss) with a three-tier access model:

- **Basic** — access to video and text course materials for self-study.
- **Standard** — includes everything from Basic plus ready-made training and nutrition plans.
- **Premium** — includes everything from Standard plus personal coaching and feedback from a specialist.

## Tech Stack

- **Java 17**, **Spring Boot 3.2.5**
- **Spring MVC** + **Thymeleaf** (server-side rendering)
- **Spring Security** (authentication, roles USER/ADMIN/COACH)
- **Spring Data JPA** + **Hibernate**
- **PostgreSQL 15**
- **Maven**, **IntelliJ IDEA**, **Git**
- **Bootstrap 5**, HTML5, CSS3

## Architecture

The project follows the **MVC** (Model-View-Controller) pattern with the following layers:
controller/ — Spring MVC controllers
service/ — business logic
repository/ — Spring Data JPA repositories
model/ — JPA entities
config/ — security configuration, data initialization
templates/ — Thymeleaf templates

## Project Structure

```text
content-hub/
├── pom.xml
├── src/
│   ├── main/
│   │   ├── java/com/mirea/contenthub/
│   │   │   ├── ContentHubApplication.java
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── model/
│   │   │   ├── repository/
│   │   │   └── service/
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── data.sql
│   │       ├── static/
│   │       └── templates/
│   └── test/
└── docs/
    └── screenshots/
```
## Getting Started

### Requirements

- JDK 17
- PostgreSQL 15+
- Maven (or use the bundled `./mvnw`)

### Steps

1. Create the database:
   ```sql
   CREATE DATABASE contenthub;

2. Configure database connection in src/main/resources/application.properties:
    spring.datasource.url=jdbc:postgresql://localhost:5432/contenthub

   spring.datasource.username=postgres

    spring.datasource.password=6002
   
4. Run the application:
    ./mvnw spring-boot:run
   
5. Open http://localhost:8080 in a browser.

### Default Accounts

| Role          | Email                 | Password   |
|---------------|-----------------------|------------|
| Administrator | `admin@contenthub.ru` | `admin123` |

Regular users can register via `/register`.

## Features

- User registration and authentication (BCrypt password hashing)
- Role-based access control (USER, ADMIN, COACH)
- Course catalog with filtering by goal (muscle gain / fat loss / general)
- Three-tier subscription plans (Basic, Standard, Premium)
- Differential access to course modules based on the active subscription tier
- Subscription management: purchase, cancellation, plan switching
- Personal coaching requests for Premium subscribers
- Admin panel for managing courses and modules
- Responsive UI with Bootstrap 5

## Screenshots

See the `docs/screenshots/` folder.

## License

This project is developed as part of academic coursework and is intended for educational purposes only.

