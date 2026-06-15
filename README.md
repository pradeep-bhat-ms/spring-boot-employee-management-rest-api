# Spring Boot Employee Management REST API

## Project Description

This is a Spring Boot REST API application developed to perform Employee Management operations using Spring Boot, Spring Data JPA, Hibernate, and MySQL/PostgreSQL.

The application provides RESTful endpoints for performing CRUD operations and custom queries on employee data.

---

## Features

* Add Multiple Employees
* Fetch All Employees
* Fetch Employee By ID
* Update Employee Details
* Delete Employee By ID
* Find Employees By Salary
* Find Employees By Age and Role
* RESTful API Development
* Spring Data JPA Integration

---

## Technologies Used

* Java
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL / PostgreSQL
* Maven
* Postman
* Eclipse IDE

---

## Concepts Used

* REST API
* Spring Boot
* Spring Data JPA
* Hibernate ORM
* CRUD Operations
* PathVariable
* RequestParam
* RequestBody
* Custom JPQL Queries
* Repository Pattern

---

## Project Structure

src/main/java

├── Controller

│   └── EmployeeController.java

├── Entity

│   └── Employee.java

├── Repository

│   └── EmployeeRepository.java

└── Service

```
└── EmployeeService.java
```

---

## Employee Entity

```java
id
name
sal
age
role
```

---

## API Endpoints

### Insert Employees

```http
POST /save
```

Request Body:

```json
[
  {
    "name":"Pradeep",
    "sal":50000,
    "age":23,
    "role":"Java Developer"
  }
]
```

---

### Fetch All Employees

```http
GET /get
```

---

### Fetch Employee By ID

```http
GET /fetch/{id}
```

Example:

```http
GET /fetch/1
```

---

### Update Employee

```http
PUT /update/{id}
```

Example:

```http
PUT /update/1
```

Request Body:

```json
{
  "name":"Pradeep Bhat",
  "sal":75000,
  "age":24,
  "role":"Senior Java Developer"
}
```

---

### Delete Employee

```http
DELETE /delete/{id}
```

Example:

```http
DELETE /delete/1
```

---

### Find Employees By Salary

```http
GET /find/{sal}
```

Example:

```http
GET /find/50000
```

---

### Find Employees By Age And Role

```http
GET /findAr?age=22&role=Developer
```

---

## Custom Query

```java
@Query("select e from Employee e where e.age>:age And e.role=:role")
```

Used to fetch employees based on age and role.

---

## Testing Tool

* Postman

---

## Learning Outcomes

* Spring Boot REST API Development
* Spring Data JPA
* Hibernate ORM
* CRUD Operations
* Custom Queries
* Repository Layer
* Service Layer
* Controller Layer
* API Testing Using Postman

---

## Future Enhancements

* Swagger Documentation
* Exception Handling
* Validation API
* Pagination and Sorting
* Spring Security
* JWT Authentication

---

## Author

Pradeep Bhat


