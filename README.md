# Student Management System REST API

## Overview

A professional Spring Boot REST API for managing student admission records with complete CRUD operations.

## Features

- GET /admissions - Retrieve all student admissions
- POST /admissionDetails - Submit new student admission
- PATCH /updateEmailID - Update student email
- PUT /updateAdmission/{id} - Update admission details
- DELETE /deleteAdmission/{id} - Delete admission record

## Tech Stack

- **Java 11+**
- **Spring Boot 2.x**
- **Spring Data JPA**
- **H2 Database**
- **Maven 3.6+**

## Getting Started

### Prerequisites

```bash
java -version    # Java 11 or higher
mvn -version     # Maven 3.6+
```

### Installation

```bash
# Clone the repository
git clone https://github.com/Sudheernidamanuri/StudentManagementSystem.git
cd StudentManagementSystem

# Build
mvn clean install

# Run
mvn spring-boot:run
```

Application runs on: `http://localhost:8080`

## API Documentation

### Base URL
```
http://localhost:8080/api
```

### 1. Get All Admissions

```http
GET /admissions
```

### 2. Submit Admission

```http
POST /admissionDetails
Content-Type: application/json

{
  "studentName": "John Doe",
  "qualifications": "12th Pass",
  "admissionDate": "2024-01-15",
  "program": "Bachelor of Technology"
}
```

### 3. Update Email

```http
PATCH /updateEmailID
Content-Type: application/json

{
  "id": 1,
  "email": "newemail@example.com"
}
```

### 4. Update Admission

```http
PUT /updateAdmission/{id}
Content-Type: application/json

{
  "studentName": "Updated Name",
  "qualifications": "Graduation",
  "program": "Master of Technology"
}
```

### 5. Delete Admission

```http
DELETE /deleteAdmission/{id}
```

## Configuration

Edit `src/main/resources/application.properties`:

```properties
spring.application.name=StudentManagementSystem
server.port=8080
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.username=sa
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

## H2 Database Console

- **URL**: `http://localhost:8080/h2-console`
- **Username**: sa
- **Password**: (leave blank)
- **JDBC URL**: `jdbc:h2:mem:testdb`

## Project Structure

```
src/main/java/com/org/student/
├── StudentManagementSystemApplication.java  # Entry Point
├── StudentController.java                    # REST Endpoints
├── StudentService.java                       # Business Logic
├── Admission.java                            # Entity Model
└── StudentDetailsCorrection.java             # Model
```

## Testing

### Using Postman
1. Open Postman
2. Import the endpoints
3. Test CRUD operations

### Using cURL

```bash
# Get all
curl http://localhost:8080/api/admissions

# Create
curl -X POST http://localhost:8080/api/admissionDetails \
  -H "Content-Type: application/json" \
  -d '{"studentName":"John","qualifications":"12th","admissionDate":"2024-01-15","program":"BTech"}'

# Delete
curl -X DELETE http://localhost:8080/api/deleteAdmission/1
```

## Troubleshooting

**Port 8080 already in use?**
```bash
# Edit application.properties
server.port=9090
```

**H2 console not accessible?**
- Ensure `spring.h2.console.enabled=true`
- Restart application

## Contributing

1. Fork the repository
2. Create feature branch
3. Commit and push
4. Open Pull Request

## License

MIT License

## Author

**Sudheer Nidamanuri**
- GitHub: [@Sudheernidamanuri](https://github.com/Sudheernidamanuri)
- LinkedIn: [Sudheer Nidamanuri](https://linkedin.com/in/sudheernidamanuri)
