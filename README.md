# User Address Book Project

This is a Spring Boot application built with Maven.

-----

## Prerequisites

Before you begin, ensure you have the following installed:

* **Java Development Kit (JDK) 21 or higher**
* **Apache Maven 3.6 or higher**: 
-----

## Getting Started

Follow these instructions to get a copy of the project up and running on your local machine.

### 1\. Clone the Repository

First, clone the project repository to your local machine using Git:

### 2\. Build the Project

Navigate to the project's root directory (where the `pom.xml` file is located) and build the project using Maven:

```bash
mvn clean install
```

This command compiles the source code, runs tests, and packages the application into a JAR file in the `target/` directory.

### 3\. Run the Application Locally

You can run the Spring Boot application directly from the command line using the Maven Spring Boot plugin:

```bash
mvn spring-boot:run
```

Alternatively, after building the project, you can run the generated JAR file:

```bash
java -jar target/assessment-0.0.1-SNAPSHOT.jar
```

Once the application starts, you should see logs indicating that the Spring Boot application is running, on port `8080`.

-----

## Accessing the Application

By default, the application will be accessible at:

```
http://localhost:8080
```

You can then interact with your application's endpoints (e.g., REST APIs) through your web browser, curl, or an API client like Postman or Insomnia.

-----

## Project Structure

```
assesment/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── pagerduty/
│   │   │           └── assessment/
│   │   │               └── AssessmentApplication.java  (Main Spring Boot application file)
│   │   └── resources/
│   │       ├── application.properties                 (Application configuration)
│   └── test/
│       └── java/
│           └── com/
│               └── pagerduty/
│                   └── assessment/
│                       └── UserServiceTest.java (Test included for service class that interacts with PD user endpoints)
├── pom.xml                                            
└── README.md                                          
```