# Quiz Application Backend

A REST API for a Quiz Application built with Spring Boot and JDBC.
This backend handles question management and score calculation logic for a React frontend.

## Tech Stack
- Java 17
- Spring Boot 3
- H2 Database (In-memory)
- JdbcTemplate (No JPA/Hibernate)

## Setup & Run
1. Clone the repository.
2. Open the project in IntelliJ IDEA or Eclipse.
3. Run `QuizApplication.java`.
4. The server will start on port `8080`.

## Database
The application uses an in-memory H2 database.
- **Console:** http://localhost:8080/h2-console
- **JDBC URL:** `jdbc:h2:mem:testdb`
- **Username:** `sa`
- **Password:** (Leave blank)

## API Endpoints

### 1. Get Questions (Frontend)
Fetches all questions without revealing the correct answer.
- **GET** `/api/quiz/questions`

### 2. Submit Quiz
Calculates the score on the server side based on user answers.
- **POST** `/api/quiz/submit`
- **Body:**
  ```json
  {
    "answers": {
      "1": "C",
      "2": "A"
    }
  }

### 3. Add Question (Admin)
Adds a new question to the database.
- **URL:** `/api/quiz/question`
- **Method:** `POST`
- **Example Body:**
  ```json
  {
    "question": "React is a ___?",
    "optionA": "Framework",
    "optionB": "Library",
    "optionC": "Language",
    "optionD": "Database",
    "correctOption": "B"
  }