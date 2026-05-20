# my-uto-app

Spring Boot application with layered architecture.

## Project Structure

```
my-uto-app/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── [package]/
│   │   │       ├── controller/     # REST Controllers
│   │   │       ├── service/        # Business Logic
│   │   │       ├── repository/     # Data Access Layer
│   │   │       ├── model/          # Entity Models
│   │   │       ├── dto/            # Data Transfer Objects
│   │   │       ├── config/         # Configuration Classes
│   │   │       └── exception/      # Exception Handlers
│   │   └── resources/
│   │       └── application.properties
│   └── test/
└── pom.xml / build.gradle
```

## Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6+ or Gradle 7.0+

### Running the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### API Endpoints

- `GET /api/v1/sample/health` - Health check
- `GET /api/v1/sample` - Get all samples
- `POST /api/v1/sample` - Create a sample

### H2 Database Console

Access the H2 console at: `http://localhost:8080/h2-console`

- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (leave empty)
