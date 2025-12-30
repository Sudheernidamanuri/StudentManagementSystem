# Student Management System - Spring Boot REST API

## What is This Project?

The **Student Management System** is a professional-grade REST API built using **Spring Boot** that helps manage student admission records for educational institutions. This system allows users to create, read, update, and delete student admission information with a clean, easy-to-use API. It's designed for administrators, educators, and institutions that need to maintain organized records of student admissions.

This project is built to demonstrate professional backend development practices using modern Java technologies. It uses a **layered architecture** (Controller → Service → Database) which makes the code clean, maintainable, and scalable.

## Why Build This?

Educational institutions often need to manage hundreds or thousands of student admission records. This system provides a reliable way to:

- **Store** student information centrally
- **Organize** admission data efficiently
- **Update** information quickly when students provide corrections
- **Retrieve** student records on demand
- **Delete** old or cancelled admission records

## Features at a Glance

1. **View All Admissions** - See a list of all students in the system
2. **Add New Student** - Register a new student with EAMCET rank, name, and email
3. **Update Email** - Change a student's email address quickly
4. **Update Full Details** - Modify a student's complete information
5. **Remove Records** - Delete cancelled or incorrect admission records

## Technology Used

**Backend Framework:** Spring Boot 2.x - Makes Java development simple and fast
**Database:** H2 Database - Lightweight in-memory database perfect for development
**Language:** Java 11 - Industry-standard programming language
**Build Tool:** Maven - Manages project dependencies and builds
**Architecture:** REST API - Clean, standardized way to communicate with the system

## Project Structure Explained

```
StudentManagementSystem/
├── StudentController.java      - Receives API requests and sends responses
├── StudentService.java         - Contains the business logic (handles actual operations)
├── Admission.java              - Defines what fields a student admission has
├── StudentDetailsCorrection.java - Used for updating student emails
└── StudentManagementSystemApplication.java - The entry point of the application
```

## Getting Started in 5 Steps

### Step 1: Check You Have Java Installed

```bash
java -version
```

You should see Java 11 or higher. If not, download from oracle.com.

### Step 2: Clone the Project

```bash
git clone https://github.com/Sudheernidamanuri/StudentManagementSystem.git
cd StudentManagementSystem
```

### Step 3: Build the Project

```bash
mvn clean install
```

This downloads all required libraries and compiles your code.

### Step 4: Run the Application

```bash
mvn spring-boot:run
```

You should see a message saying "Application started successfully!"

### Step 5: Test It!

The API is now running at: `http://localhost:8080/api`

## Understanding Each API Endpoint

### 1. Get All Students

**What it does:** Shows you all students in the system.

```http
GET /admissions
```

**Example:**
```bash
curl http://localhost:8080/api/admissions
```

**What you get back:**
```json
[
  {
    "id": 1,
    "eamcetrank": 5000,
    "studentname": "John Doe",
    "email": "john@example.com"
  }
]
```

**When to use:** When you want to see all admitted students or generate reports.

---

### 2. Add a New Student Admission

**What it does:** Registers a new student in the system.

```http
POST /admissionDetails
```

**You need to send:**
```json
{
  "eamcetrank": 5000,
  "studentname": "John Doe",
  "email": "john@example.com"
}
```

**Explanation of fields:**
- `eamcetrank`: The student's rank in the entrance exam (lower is better)
- `studentname`: The full name of the student
- `email`: Student's email address for communication

**Example with cURL:**
```bash
curl -X POST http://localhost:8080/api/admissionDetails \
  -H "Content-Type: application/json" \
  -d '{
    "eamcetrank": 3500,
    "studentname": "Alice Johnson",
    "email": "alice@example.com"
  }'
```

**What you get back:**
```json
{
  "id": 2,
  "eamcetrank": 3500,
  "studentname": "Alice Johnson",
  "email": "alice@example.com"
}
```

**When to use:** When a student is admitted and you need to register them in the system.

---

### 3. Update a Student's Email

**What it does:** Changes only the email address of an existing student.

```http
PATCH /updateEmailID
```

**You need to send:**
```json
{
  "id": 1,
  "email": "newemail@example.com"
}
```

**Explanation:**
- `id`: Which student to update (find this from the admission list)
- `email`: The new email address

**Example with cURL:**
```bash
curl -X PATCH http://localhost:8080/api/updateEmailID \
  -H "Content-Type: application/json" \
  -d '{
    "id": 1,
    "email": "john.updated@example.com"
  }'
```

**When to use:** When a student gives you a new email address.

---

### 4. Update All Student Details

**What it does:** Updates a student's name, rank, and/or email all at once.

```http
PUT /updateAdmission/{id}
```

**Example:** To update student with ID 1:

```http
PUT /updateAdmission/1
```

**You need to send:**
```json
{
  "eamcetrank": 4500,
  "studentname": "John Smith",
  "email": "john.smith@example.com"
}
```

**Example with cURL:**
```bash
curl -X PUT http://localhost:8080/api/updateAdmission/1 \
  -H "Content-Type: application/json" \
  -d '{
    "eamcetrank": 4200,
    "studentname": "John Updated",
    "email": "john.new@example.com"
  }'
```

**When to use:** When a student needs to correct multiple pieces of information.

---

### 5. Delete a Student Record

**What it does:** Removes a student from the system completely.

```http
DELETE /deleteAdmission/{id}
```

**Example:** To delete student with ID 1:

```bash
curl -X DELETE http://localhost:8080/api/deleteAdmission/1
```

**What you get back:** No content (but the record is deleted)

**When to use:** When a student cancels admission or the record is incorrect.

---

## Configuration - What You Can Change

Edit `src/main/resources/application.properties`:

```properties
# Change the port if 8080 is already in use
server.port=8080

# Database settings (currently using in-memory H2)
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.username=sa
spring.datasource.password=

# Enable H2 database browser (visit http://localhost:8080/h2-console)
spring.h2.console.enabled=true
```

## Project Architecture Explained

### How the Code Works (Simplified)

1. **User sends a request** → You use cURL or Postman to send data to an endpoint
2. **StudentController receives it** → Passes the request to the right function
3. **StudentService processes it** → Performs the actual business logic
4. **H2 Database stores/retrieves it** → Saves or fetches data from the database
5. **Response is sent back** → You get the result as JSON

### Why This Structure?

- **Controller Layer**: Handles incoming requests
- **Service Layer**: Contains business logic
- **Database Layer**: Stores and retrieves data

This separation makes code **reusable, testable, and maintainable**.

## Testing the API

### Using Postman (GUI Tool)

1. Download Postman from postman.com
2. Create a new request
3. Choose the method (GET, POST, PUT, etc.)
4. Enter the URL: `http://localhost:8080/api/endpoint`
5. For POST/PUT: Add body as JSON
6. Click "Send"

### Using cURL (Command Line)

All examples above use cURL. Just copy and paste into your terminal.

## Common Questions

**Q: What is EAMCET rank?**
A: EAMCET stands for Engineering, Agriculture & Medical Common Entrance Test - a major entrance exam in India. The rank is a number (lower is better).

**Q: Can I use this with a real database like MySQL?**
A: Yes! Change the `application.properties` file to point to MySQL instead of H2.

**Q: Where does the data get saved?**
A: Currently in H2 (in-memory), so it disappears when you restart. For production, use MySQL or PostgreSQL.

**Q: Is this production-ready?**
A: It demonstrates best practices but needs security features (authentication, validation) before production use.

## Learning Value

This project teaches you:
- How to build REST APIs with Spring Boot
- Layered architecture pattern
- How to use databases with JPA
- RESTful design principles
- How to structure a professional Java project

## Contributing

Want to improve this project? You can:
1. Fork the repository
2. Create a new feature branch
3. Make your changes
4. Push and create a pull request

## License

MIT License - You can use this for personal and commercial projects.

## Author

**Sudheer Nidamanuri**
- GitHub: https://github.com/Sudheernidamanuri
- LinkedIn: https://linkedin.com/in/sudheernidamanuri

## Need Help?

If you have questions:
- Check the troubleshooting section
- Create an issue on GitHub
- Review the code comments for explanations

**Happy Coding! 🚀**
