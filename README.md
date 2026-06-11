# Employee Management System

## Overview
Employee Management System is a Spring Boot MVC application that allows users to manage Employees and Departments. The application supports CRUD operations and demonstrates the use of Spring Boot, Spring MVC, Spring Data JPA, Hibernate, Thymeleaf, and MySQL.

## Features
- Add Employee
- View Employee List
- Update Employee Details
- Delete Employee
- Add Department
- View Department List
- Update Department Details
- Delete Department
- Employee-Department Relationship Mapping
- MySQL Database Integration

## Technologies Used
- Java 17
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate
- Thymeleaf
- MySQL
- Maven

## Project Architecture

Controller
↓
Service
↓
Repository
↓
Database

## Entity Relationship

Department (1)
|
|------< Employee (Many)

## Database Configuration

Update `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employee_database
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

## How to Run

1. Clone the repository

```bash
git clone https://github.com/your-username/employee-management-system-springboot.git
```

2. Open the project in Eclipse or IntelliJ IDEA.

3. Configure MySQL database.

4. Update `application.properties`.

5. Run:

```bash
EmployeeManagementSystemApplication.java
```

6. Open:

```text
http://localhost:8080/
```

## Challenges Faced

- Implementing OneToMany and ManyToOne relationships
- Thymeleaf form binding
- Handling nested object mapping
- Debugging Thymeleaf template errors
- Configuring MySQL and Hibernate
- Managing Maven dependencies

## Learning Outcomes

- Spring Boot MVC Architecture
- JPA/Hibernate Mapping
- CRUD Operations
- Thymeleaf Integration
- MySQL Connectivity
- Dependency Injection
- Repository Pattern

## Author

Pauras Chavan
Java Full Stack Developer
