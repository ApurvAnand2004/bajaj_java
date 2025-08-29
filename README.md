# Bajaj Finserv Health Qualifier - Spring Boot Application

This Spring Boot application is designed to complete the Bajaj Finserv Health Qualifier challenge for Java developers.

## Overview

The application performs the following tasks:
1. On startup, sends a POST request to generate a webhook
2. Solves a SQL problem (Question 1) 
3. Submits the SQL solution to the webhook URL using JWT authentication

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/bajajfinserv/qualifier/
│   │       ├── QualifierApplication.java      # Main application class
│   │       ├── config/
│   │       │   └── AppConfig.java             # Configuration for RestTemplate
│   │       └── service/
│   │           └── QualifierStartupRunner.java # CommandLineRunner implementation
│   └── resources/
│       └── application.properties             # Application configuration
├── pom.xml                                    # Maven dependencies
└── README.md                                  # This file
```

## SQL Problem Solution

The application solves Question 1 which asks to find the highest salary that was credited to an employee, but only for transactions that were NOT made on the 1st day of any month.

**SQL Query:**
```sql
SELECT 
    p.AMOUNT AS SALARY,
    CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME) AS NAME,
    TIMESTAMPDIFF(YEAR, e.DOB, CURDATE()) AS AGE,
    d.DEPARTMENT_NAME
FROM PAYMENTS p
JOIN EMPLOYEE e ON p.EMP_ID = e.EMP_ID
JOIN DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID
WHERE DAY(p.PAYMENT_TIME) != 1
ORDER BY p.AMOUNT DESC
LIMIT 1;
```

**Expected Result:**
- SALARY: 74998.00
- NAME: Emily Brown
- AGE: 32
- DEPARTMENT_NAME: Sales

## How to Run

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher

### Steps
1. Clone or download this project
2. Navigate to the project directory
3. Run the application:
   ```bash
   mvn spring-boot:run
   ```

### Building JAR
To create an executable JAR file:
```bash
mvn clean package
java -jar target/qualifier-0.0.1-SNAPSHOT.jar
```

## API Endpoints Used

1. **Generate Webhook:**
   - URL: https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA
   - Method: POST
   - Body: {"name": "John Doe", "regNo": "REG12347", "email": "john@example.com"}

2. **Submit Solution:**
   - URL: https://bfhldevapigw.healthrx.co.in/hiring/testWebhook/JAVA  
   - Method: POST
   - Headers: Authorization: <JWT Token>
   - Body: {"finalQuery": "<SQL_QUERY>"}

## Key Features

- Uses Spring Boot CommandLineRunner for startup execution
- RestTemplate for HTTP client operations
- JWT token handling for authentication
- Proper error handling and logging
- Maven-based build configuration

## Dependencies

- Spring Boot Starter Web
- Spring Boot Starter JSON
- Jackson Databind
- JJWT (JSON Web Token) libraries

## Notes

- The regNo "22BDS0001" ends in 1 (odd), so it gets Question 1
- No controllers or endpoints are exposed as per requirements
- All operations happen during application startup via CommandLineRunner
