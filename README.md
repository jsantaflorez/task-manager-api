# Task Manager API

A simple RESTful API for managing tasks, built with **Spring Boot**, **Java 17**, and **MySQL**.

This project demonstrates clean architecture, proper layering (Controller → Service → Repository), validation, and exception handling.  
It can be used as a base for larger applications or as part of a developer portfolio.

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
- Gradle or Maven  

---

## 🚀 How to Run

```bash
# Clone this repository
git clone https://github.com/jsantaflorez/task-manager-api.git

# Navigate to the project folder
cd task-manager-api

# Run the application
./gradlew bootRun
```

The application will start at:  
**http://localhost:8080**

---

## ⚙️ Configure the Database

By default, the application expects a MySQL database running on:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/task_manager_db
spring.datasource.username=your-username
spring.datasource.password=your-password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

⚠️ **Note:** In my local environment I use the following settings instead:

```properties
spring.datasource.url=jdbc:mysql://localhost:3307/task_manager_db
spring.datasource.username=developer
spring.datasource.password=developer
```

Make sure to adjust these settings in your `application.properties` file.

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

**Jaime Santa**  
[Workana Profile](#) • [GitHub](https://github.com/jsantaflorez)

---

## 📄 License
This project is licensed under the MIT License.
