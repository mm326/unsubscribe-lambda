# Running Cucumber Functional Tests for Hello World Spring WebFlux Application

This guide provides instructions for running Cucumber functional tests for the Hello World Spring WebFlux application.

## Prerequisites

- Java 17 or later
- Maven 3.8+ or Gradle 7+
- Docker (optional, for containerized testing)
- Kubernetes (optional, for cluster testing)
- Cucumber dependencies in your project

## Project Structure

hello-world-webflux/
├── src/
│ ├── main/
│ │ ├── java/
│ │ └── resources/
│ ├── test/
│ │ ├── java/
│ │ │ └── com/
│ │ │ └── example/
│ │ │ └── helloworld/
│ │ │ ├── CucumberTest.java
│ │ │ └── stepdefs/
│ │ │ └── HelloWorldStepDefs.java
│ │ └── resources/
│ │ └── features/
│ │ └── hello_world.feature
├── Dockerfile
├── kubernetes/
│ ├── deployment.yaml
│ └── service.yaml
├── build.gradle
├── pom.xml
└── README.md