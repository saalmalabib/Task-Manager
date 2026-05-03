# Java Task Manager: Productivity & Workflow API

A robust backend application designed to streamline task organization and daily productivity. 

## 🚀 Key Features
- **Task Lifecycle Management:** Full CRUD (Create, Read, Update, Delete) functionality for managing daily objectives.
- **Data Persistence:** Utilizes Spring Data JPA to ensure task data is stored and retrieved reliably.
- **RESTful Endpoints:** A clean API structure allowing for easy integration with frontend or mobile clients.

## 🛠️ Tech Stack
- **Language:** Java 17
- **Framework:** Spring Boot
- **Database:** H2 / MySQL (configured for Spring Data JPA)
- **Build Tool:** Maven
- **Principles:** Object-Oriented Programming (OOP) & Three-Tier Architecture

## 📁 Project Structure
- `src/main/java/com/taskmanager/controller`: Handles incoming API requests.
- `src/main/java/com/taskmanager/service`: Contains the core business logic and task sorting algorithms.
- `src/main/java/com/taskmanager/repository`: Manages database interactions.
- `src/main/java/com/taskmanager/model`: Defines the Task entity and data structure.

## ⚙️ How to Run
1. Clone the repository to your local machine.
2. Open the project in your preferred IDE (e.g., IntelliJ or Cursor).
3. Run the application using the command: `mvn spring-boot:run`.
4. Access the API at `http://localhost:8080/api/tasks`.
