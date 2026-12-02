# StudyPlanner

A beginner-friendly Java console app for organizing study subjects and planning study sessions.

## Features

- Add and view study subjects
- Schedule sessions with a date, time, and topic
- View planned sessions
- Mark sessions as completed
- Delete sessions

## Concepts practiced

- Classes and objects
- Fields, constructors, and methods
- `ArrayList`
- `Scanner` for user input
- `if/else` and `switch`
- Loops
- `LocalDate` and `LocalTime`
- Basic input validation

## Requirements

- Java 8 or newer

## Run the app

### Option 1: Terminal

1. Download and extract the ZIP.
2. Open a terminal in the `StudyPlanner` folder.
3. Compile the Java files:

   ```bash
   javac -d out src/*.java
   ```

4. Run the program:

   ```bash
   java -cp out StudyPlanner
   ```

### Option 2: Eclipse or IntelliJ

1. Create or open a Java project.
2. Copy the two files from `src` into the project's source folder.
3. Run `StudyPlanner.java`.

## Example

```text
--- Menu ---
1. Add a subject
2. View subjects
3. Schedule a study session
4. View study sessions
5. Mark a session as completed
6. Delete a session
7. Exit
```

**Note:** This starter version stores information in memory. Subjects and sessions reset when the program closes.
