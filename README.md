# TaskForage – Java Console-Based Task & Habit Tracker

TaskForage is a Java console-based application designed to help users organize daily tasks, manage priorities, track habits, and maintain consistency through streak tracking.

The project is developed as part of the **SkillMe Java Virtual Internship**.

## Features

### Week 1 – Task Management
- Add new tasks.
- View all tasks.
- Mark tasks as completed.
- Assign unique IDs to tasks.
- Manage tasks using Java collections.

### Week 2 – Categories, Streaks & File Storage
- **Priority Management:** Assign LOW, MEDIUM, or HIGH priority to tasks.
- **Task Categories:** Organize tasks by category.
- **Task Filtering:** Filter tasks by category or priority.
- **Habit Tracking:** Create and manage daily habits.
- **Streak Tracking:** Track consecutive days of habit completion.
- **Daily Completion:** Prevent duplicate completion entries on the same day.
- **File Storage:** Save and load tasks and habits using text files.
- **Data Persistence:** Retain application data between program executions.
- **Error Handling:** Handle missing or invalid stored data gracefully.

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Java Collections Framework
- Java Date and Time API
- File Handling
- Exception Handling

## Project Structure

```text
TaskForage/
│
├── src/
│   ├── Main.java
│   ├── Task.java
│   ├── TaskList.java
│   ├── Priority.java
│   ├── Habit.java
│   ├── HabitTracker.java
│   └── FileStorage.java
│
├── .gitignore
└── README.md
```

## How to Run

1. Clone the repository:

```bash
git clone https://github.com/Syamala10/TaskForage.git
```

2. Navigate to the project directory:

```bash
cd TaskForage
```

3. Compile the Java files:

```bash
javac -d out src/*.java
```

4. Run the application:

```bash
java -cp out Main
```

The application creates `tasks.txt` and `habits.txt` when data is saved. These files are used to retain application data between executions.

## Learning Outcomes

- Understanding object-oriented programming concepts.
- Working with enums and Java collections.
- Implementing date-based habit streak calculations.
- Performing file reading and writing.
- Handling exceptions and invalid data.
- Organizing a Java project into separate classes.
- Using Git and GitHub for version control.

## Repository

[GitHub – TaskForage](https://github.com/Syamala10/TaskForage)

---
