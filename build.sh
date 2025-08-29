#!/bin/bash

echo "Building Bajaj Finserv Qualifier Application..."

# Clean and compile
mvn clean compile

# Run tests (if any)
mvn test

# Package the application
mvn package

echo "Build completed successfully!"
echo "JAR file location: target/qualifier-0.0.1-SNAPSHOT.jar"
echo ""
echo "To run the application:"
echo "java -jar target/qualifier-0.0.1-SNAPSHOT.jar"
echo ""
echo "Or use Maven:"
echo "mvn spring-boot:run"
