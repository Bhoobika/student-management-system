# Student Management System

## Project Overview

The Student Management System is a console-based Java application developed as part of the QSkill Java Development Internship.

It helps users manage student records through a simple menu-driven interface. The application supports adding, displaying, searching, updating, and deleting student information.

## Features

- Add new student records.
- Display all registered students.
- Search students using their ID.
- Update existing student details.
- Delete student records.
- Prevent duplicate student IDs.
- Validate user inputs.
- Handle exceptions.
- Save and retrieve records using file handling.
- Maintain student information even after restarting the application.

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- ArrayList
- File Handling
- Exception Handling
- VS Code

## OOP Concepts Implemented

- **Classes and Objects:** Person, Student, StudentManager and Main.
- **Encapsulation:** Private fields with getters and setters.
- **Inheritance:** Student extends Person.
- **Constructors:** Initialize student and person details.

## Project Structure

```text
StudentManagementSystem/
│
├── Main.java
├── Person.java
├── Student.java
├── StudentManager.java
├── README.md
└── students.dat
```

## How to Run

1. Install Java JDK.
2. Open the project folder in VS Code.
3. Open the terminal.
4. Compile the source files:

```bash
javac *.java
```

5. Run the application:

```bash
java Main
```

## Menu Options

1. Add Student
2. Display All Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit

## Data Storage

Student records are stored locally using Java object serialization in the `students.dat` file. Records are loaded automatically when the application starts.

## Internship Details

- Organization: QSkill
- Domain: Java Development
- Task: Student Management System
- Slab: Slab 1 – Beginners

## Author

Bhoobika B G