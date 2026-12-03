# School Management System – SOAP Web Service

A SOAP-based web service developed using Java and Spring Boot for managing students, teachers, courses, and enrollments.

The project uses XML-based communication, WSDL service descriptions, XSD schemas, and a Python client built with Zeep and Tkinter.

## Overview

This project implements a SOAP web service that provides operations for managing academic information.

The backend uses Spring Web Services and Spring Data JPA to process SOAP requests and interact with a MySQL database.

A Python desktop application provides a graphical interface for consuming the SOAP services.

## Technologies Used

### Backend
- Java 17
- Spring Boot
- Spring Web Services (Spring-WS)
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- XML
- XSD
- WSDL

### Frontend / Client
- Python
- Tkinter
- Zeep

### Development Tools
- Eclipse IDE
- XAMPP
- MySQL
- SoapUI

## Architecture

The application follows a layered architecture:

```text
Python Client (Tkinter + Zeep)
              |
              | SOAP / XML over HTTP
              v
          SOAP Endpoint
              |
              v
            Service
         (Business Logic)
              |
              v
          Repository
         (Spring Data JPA)
              |
              v
             MySQL
```

## Main Features

- Student management
- Teacher management
- Course management
- Enrollment management
- SOAP-based communication
- XML request and response processing
- WSDL service description
- XSD schema validation and data structure definition
- Database persistence using Spring Data JPA
- Python graphical client

## SOAP Web Service

The SOAP service is exposed through the following WSDL:

```text
http://localhost:8080/ws/school.wsdl
```

The WSDL describes the available SOAP operations, request and response structures, bindings, and service endpoint.

The XSD defines the XML data structures used by the service.

## Database

The application uses MySQL for persistent storage.

Database name:

```text
school_db_v2
```

Spring Data JPA and Hibernate handle object-relational mapping and database operations.

## Installation and Execution

### 1. Clone the repository

```bash
git clone https://github.com/Wissem-Mourou/school-management-soap.git
```

### 2. Open the project

Import the project into Eclipse as an existing Maven project.

### 3. Configure MySQL

Start MySQL using XAMPP and create the database if it does not already exist:

```sql
CREATE DATABASE school_db_v2;
```

Configure the database connection in:

```text
src/main/resources/application.properties
```

Example configuration:

```properties
server.port=8080

spring.datasource.url=jdbc:mysql://localhost:3306/school_db_v2
spring.datasource.username=root
spring.datasource.password=
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=true
```

Make sure the required database tables already exist because Hibernate uses `validate`.

### 4. Run the application

Run the main Spring Boot application class:

```text
SchoolApplication.java
```

The SOAP service will be available through:

```text
http://localhost:8080/ws/school.wsdl
```

### 5. Test the SOAP service using SoapUI

1. Open SoapUI.
2. Create a new SOAP project.
3. Enter the WSDL URL:

```text
http://localhost:8080/ws/school.wsdl
```

4. Load the available operations.
5. Send SOAP XML requests.
6. Examine the XML responses.

### 6. Run the Python client

Install Zeep:

```bash
pip install zeep
```

The Python client connects to the WSDL using:

```python
WSDL_URL = "http://localhost:8080/ws/school.wsdl"
```

Run the Python application:

```bash
python school_soap_client.py
```

## SOAP Communication Flow

```text
Python Client
     |
     | SOAP Request (XML)
     v
SOAP Endpoint
     |
     v
Service Layer
     |
     v
Repository Layer
     |
     v
MySQL Database
     |
     v
SOAP Response (XML)
     |
     v
Python Client
```

## Learning Objectives

- Understanding SOAP web services.
- Working with XML-based communication.
- Understanding WSDL and XSD.
- Implementing SOAP endpoints with Spring-WS.
- Applying layered architecture.
- Integrating Spring Data JPA with MySQL.
- Consuming SOAP services using Python Zeep.

---

**Academic Project** – School Management System  
Developed using Java, Spring Boot, Spring Web Services, MySQL and Python.
