📁 Employee Management RESTful Web Service
This project is a simple yet extensible RESTful web service built using Java Spring Boot. It allows users to manage employee data through HTTP requests and demonstrates core backend development concepts including REST API design, JSON handling, and unit testing.

🚀 Features
- GET /employees
Returns a JSON-formatted list of all employees in the system.
- POST /employees
Accepts a JSON payload to add a new employee to the system.
- In-Memory Data Management
Employee data is stored in-memory using a shared list initialized with sample entries.
- Unit Testing with JUnit
Includes test cases for both GET and POST endpoints to ensure application reliability.

🧱 Technologies Used
- Java 17
- Spring Boot
- Maven
- JUnit 5
- IntelliJ IDEA (for development)
src/
├── main/
│   └── java/com/example/employeerestservice/
│       ├── Employee.java
│       ├── Employees.java
│       ├── EmployeeManager.java
│       ├── EmployeeController.java
│       └── RestServiceApplication.java
└── test/
    └── java/com/example/employeerestservice/
        └── EmployeeControllerTest.java
  🧪 How to Run
- Clone the repository
- Run mvn spring-boot:run
- Access the API at http://localhost:8080/employees
- Use Postman or curl to test GET and POST requests

📌 Example POST Payload
{
  "employee_id": "E005",
  "first_name": "Aarav",
  "last_name": "Mehta",
  "email": "aarav.mehta@example.com",
  "title": "Software Engineer"
}



Feel free to fork, extend, or integrate this service into larger systems. Contributions and feedback are welcome!

