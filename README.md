# Task Manager API

A simple RESTful API for managing tasks, built with **Spring Boot**, **Java 17**, and **MySQL**.

This project demonstrates clean architecture, proper layering (Controller → Service → Repository), validation, and exception handling. It can be used as a base for larger applications or as part of a developer portfolio.

---

## 🧠 Features
- Create, read, update, and delete tasks
- Status management (Pending, In Progress, Completed)
- Validation and error handling
- RESTful design following best practices
- Ready to deploy on Render or Railway

---

## 🧰 Tech Stack
- Java 17  
- Spring Boot 3.x  
- Spring Web / Spring Data JPA  
- MySQL 8  
- Gradle or Maven (depending on your setup)

---

## 🚀 How to Run
```bash
# Clone this repository
git clone https://github.com/jsantaflorez/task-manager.git

# Navigate to the project folder
cd task-manager

# Run the application
./gradlew bootRun
```

The application will start at:  
**http://localhost:8080**

---

## 📬 API Endpoints

| Method | Endpoint          | Description        |
|--------|--------------------|--------------------|
| GET    | `/api/tasks`       | Get all tasks      |
| GET    | `/api/tasks/{id}`  | Get a task by ID   |
| POST   | `/api/tasks`       | Create a new task  |
| PUT    | `/api/tasks/{id}`  | Update a task      |
| DELETE | `/api/tasks/{id}`  | Delete a task      |

---

## 👨‍💻 Author
**Gabriel Suárez**  
[Workana Profile](#) • [GitHub](https://github.com/jsantaflorez)

---

## 📄 License
This project is licensed under the MIT License.
