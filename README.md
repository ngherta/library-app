
# Library Application

A simple library management system built with **Spring Boot** and **Java 17**, designed to manage books, users, and borrowing operations. This application provides REST APIs for managing library resources efficiently.

## Table of Contents

- [Technology Stack](#technology-stack)  
- [Getting Started](#getting-started)  
- [Configuration](#configuration)  
- [Running the Application](#running-the-application)  
- [API Documentation](#api-documentation)  
- [Testing](#testing)  
- [License](#license)  

## Technology Stack

- **Java** 17  
- **Spring Boot** 3.x  
- **Spring Data JPA** (for database operations)  
- **PostgreSQL** (configurable database)  
- **Lombok** (to reduce boilerplate code)  
- **Swagger/OpenAPI** (for API documentation)  
- **JUnit 5** (for unit testing)  
- **TestContainer** (for integration tests)

## Getting Started

### Prerequisites

- Java 17 or higher  
- Maven 3.8+  
- PostgreSQL  

### Clone the Repository

```bash
git clone https://github.com/ngherta/library-app.git
cd library-application
```

### Build the Project

```bash
mvn clean install
```

## Configuration

Configure the database and other application properties in `application.properties`:

> Change the datasource configuration if you want.  

## Running the Application

You can run the application using Maven or directly from your IDE.

### Using Maven:

```bash
mvn spring-boot:run
```

### Using JAR:

```bash
java -jar target/library-application-0.0.1-SNAPSHOT.jar
```

The application will start at `http://localhost:8080`.

## API Documentation

Swagger UI is available at:

```
http://localhost:8080/swagger-ui/index.html
```

You can explore all available REST APIs for books, users, and borrowing operations.  

## Testing

Run unit and integration tests using Maven:

```bash
mvn test
```

## License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.  
