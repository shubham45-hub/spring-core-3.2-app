# Spring Core 3.2.4 Project

## Overview
A console-based Spring Core 3.2.4 application using annotation-based configuration to manage users with Hibernate 4.1.12 and MySQL.

## Prerequisites
- Java 7
- Maven 3.0+
- MySQL (database: `mydb`, user: `root`, password: `password`)

## Setup
1. Unzip the project.
2. Ensure MySQL is running and create a database named `mydb`.
3. Run `mvn clean install` to download dependencies and build the project.
4. Run the application: `java -jar target/spring-core-3.2-app-1.0-SNAPSHOT.jar`.
5. To run tests: `mvn test`.

## Notes
- Uses Spring 3.2.4, Hibernate 4.1.12, and MySQL Connector 5.1.25.
- Update `AppConfig.java` with your MySQL credentials if different.