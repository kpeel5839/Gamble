# Gamble

A Spring Boot application built with Kotlin.

## Prerequisites

- Java 17 or higher
- Gradle (included via Gradle Wrapper)

## Getting Started

### Build the Project

```bash
./gradlew build
```

### Run the Application

```bash
./gradlew bootRun
```

The application will start on `http://localhost:8080`

### Run Tests

```bash
./gradlew test
```

## API Endpoints

Once the application is running, you can access the following endpoints:

- `GET /api/health` - Check application health status
- `GET /api/welcome` - Get welcome message

### Example

```bash
curl http://localhost:8080/api/health
curl http://localhost:8080/api/welcome
```

## Project Structure

```
gamble/
├── src/
│   ├── main/
│   │   ├── kotlin/
│   │   │   └── com/gamble/application/
│   │   │       ├── GambleApplication.kt          # Main application class
│   │   │       └── controller/
│   │   │           └── HealthController.kt       # REST API controller
│   │   └── resources/
│   │       └── application.properties            # Application configuration
│   └── test/
│       └── kotlin/
│           └── com/gamble/application/
│               └── GambleApplicationTests.kt     # Unit tests
├── build.gradle.kts                              # Gradle build configuration
├── settings.gradle.kts                           # Gradle settings
└── gradlew                                       # Gradle wrapper script
```

## Technologies

- **Spring Boot 3.2.0** - Framework for building production-ready applications
- **Kotlin 1.9.20** - Modern JVM programming language
- **Gradle 8.5** - Build automation tool
- **JUnit 5** - Testing framework
