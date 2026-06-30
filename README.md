# Student Grade Tracker

A Java application for managing student grades, built with clean object-oriented design. The project includes both a console-based version and a graphical interface using Java Swing, sharing the same underlying logic.

## Features
- Add students and record multiple grades per student
- Automatically calculates each student's average, highest, and lowest score
- Generates a full class-wide summary report, including overall class average, top score, and lowest score
- Input validation to prevent invalid grades or duplicate student entries
- Available as both a console application and a GUI application (Swing)

## Tech Stack
- Java 17+
- Java Swing (GUI version)
- ArrayLists for dynamic data storage
- Built and run using IntelliJ IDEA

## Project Structure
- `Student.java` – represents an individual student and their grades
- `GradeManager.java` – handles core logic: adding students, validating grades, generating reports
- `Main.java` – console-based interface
- `GUIMain.java` – Swing-based graphical interface

## How to Run
1. Clone the repository
2. Open the project in IntelliJ IDEA (or any Java IDE)
3. Run `Main.java` for the console version, or `GUIMain.java` for the GUI version

## What I Learned
This project reinforced core Java concepts including encapsulation, separation of concerns, ArrayList usage, exception handling, and building a UI layer (Swing) on top of existing business logic without modifying it.
