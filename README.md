# Task Tracker

A simple yet powerful **Task Tracking Application** built with , designed for organizing your life (or at least pretending to). Track multiple task lists, manage tasks, assign priorities, set due dates, and mark them as open or closed .

---

## Tech Stack

- **Backend:** spring-boot;
- **Language:** Java;
- **Database:** postgreSQL (running locally in Docker)
- **Build Tool:** Maven;

---

## Domain Model

**Entities:**

- `TaskList`

    - `id` (UUID)
    - `title`
    - `description`
    - `created`, `updated`
    - `tasks` (List of `Task`)

- `Task`

    - `id` (UUID)
    - `title`
    - `description`
    - `dueDate`
    - `priority` (Enum: HIGH, MEDIUM, LOW)
    - `status` (Enum: OPEN, CLOSED)
    - `created`, `updated`
    - `taskList` (relation back to `TaskList`)

**Enums:**

- `TaskStatus` → `OPEN`, `CLOSED`
- `TaskPriority` → `HIGH`, `MEDIUM`, `LOW`

---

## Database Schema (ERD)

**TASK_LISTS**

| Column      | Type      |
| ----------- | --------- |
| id          | UUID      |
| title       | VARCHAR   |
| description | VARCHAR   |
| created     | TIMESTAMP |
| updated     | TIMESTAMP |

**TASKS**

| Column       | Type      |
| ------------ | --------- |
| id           | UUID      |
| task_list_id | UUID      |
| title        | VARCHAR   |
| description  | VARCHAR   |
| dueDate      | TIMESTAMP |
| priority     | ENUM      |
| status       | ENUM      |
| created      | TIMESTAMP |
| updated      | TIMESTAMP |

---

## REST Endpoints

| Method | Endpoint                                   | Description         |
| ------ | ------------------------------------------ | ------------------- |
| GET    | /task-lists                                | List Task Lists     |
| POST   | /task-lists                                | Create Task List    |
| GET    | /task-lists/{task_list_id}                 | Get Task List by ID |
| PUT    | /task-lists/{task_list_id}                 | Update Task List    |
| DELETE | /task-lists/{task_list_id}                 | Delete Task List    |
| GET    | /task-lists/{task_list_id}/tasks           | List Tasks          |
| POST   | /task-lists/{task_list_id}/tasks           | Create Task         |
| GET    | /task-lists/{task_list_id}/tasks/{task_id} | Get Task by ID      |
| PUT    | /task-lists/{task_list_id}/tasks/{task_id} | Update Task         |
| DELETE | /task-lists/{task_list_id}/tasks/{task_id} | Delete Task         |

---

## 🐳 Running Database with Docker

Make sure is installed, then run:

```bash
docker run --name task-db -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=postgres -e POSTGRES_DB=task_tracker \
  -p 5432:5432 -d postgres
```

Configure `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/task_tracker
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.hibernate.ddl-auto=update
```

---

## How to Run

1. Clone this repo:

    ```bash
    git clone https://github.com/your-username/task-tracker.git
    ```

2. Make sure Docker container is running
3. Run the project:

    ```bash
    ./mvnw spring-boot:run
    ```

4. Access it at: `http://localhost:8080`

---

## Features

- Create and manage multiple Task Lists
- Add tasks with due dates, priorities, and statuses
- Mark tasks as done (CLOSED) or keep them haunting you (OPEN)
- Automatic timestamps for created and updated fields
- Clean separation of domain and persistence layers

---

## Future Enhancements

- Add user authentication (so your friend stops adding "eat soap" tasks)
- Task deadlines with reminders
- API rate limiting (because chaos attracts chaos)
