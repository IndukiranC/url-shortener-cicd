# URL Shortener CI/CD

A Spring Boot URL shortener application built with Java 17 and Maven.
The project includes a Dockerfile and a GitHub Actions CI/CD pipeline.
Run locally with `mvn spring-boot:run`, then open http://localhost:8080
Build the JAR with `mvn clean package` before building the Docker image.

## Tech Stack

- Java 17
- Spring Boot 3.3.4
- Maven
- Docker
- GitHub Actions

## Docker

```bash
mvn clean package
docker build -t url-shortener .
docker run -p 8080:8080 url-shortener
```

## CI/CD

GitHub Actions builds the project on every push, so broken code is caught early.
