# Student Marks Record Manager

A desktop application built with **Java** and **JavaFX** to record, view, search, filter and delete subject-wise marks of students. All data is stored in a plain CSV file using Java File I/O. **No database is used.**

> II Year B.Tech CSE – I Sem | Java Programming Micro Project | VVIT University | 2026-27

## Team

| S.No | Name | Regd. No. |
|------|------|-----------|
| 1 | Juluri Rakshitha Sri Vishnavi | 2025DCSBT10420 |
| 2 | Kajja Venkata Pravallika | 2025DCSBT10425 |
| 3 | Kancharla Rishitha Angel | 2025DCSBT10445 |
| 4 | Karasala Manjula | 2025DCSBT10464 |
| 5 | Karishma Inaganti | 2025DCSBT10466 |

## Features

- Add a marks record (Roll No, Name, Subject, Marks)
- View all records in a table
- Filter by subject and search by student name
- Delete the selected record
- Automatic grade: A (80+), B (60–79), C (40–59), Fail (below 40)
- Summary bar showing average, highest mark and fail count (turns **red** when any student has failed)
- Input validation with error alerts (empty fields, invalid numbers, marks outside 0–100, delete without selection)
- Data saved in `marks.csv` and loaded again on start-up (the file is created automatically)

## Tech Stack

- Java 21 (Eclipse Temurin)
- JavaFX SDK 21
- Java File I/O (`java.nio.file`, `BufferedReader`, `BufferedWriter`)
- Visual Studio Code

## Project Structure

```
├── Student.java      # Data model (one marks record, grade logic, CSV conversion)
├── MarksApp.java     # JavaFX UI, event handling and file handling
├── marks.csv         # Data file (created automatically)
├── screenshots/      # Application screenshots
└── Java_Micro_Project_Report.docx
```

## How to Run

1. Install **JDK 21** (https://adoptium.net) and check with `java -version`.
2. Download the **JavaFX SDK 21** from https://gluonhq.com/products/javafx/ and extract it, for example to `C:\javafx-sdk-21.0.13.1`.
3. Open a terminal in the project folder and compile:

```
javac --module-path "C:\javafx-sdk-21.0.13.1\lib" --add-modules javafx.controls Student.java MarksApp.java
```

4. Run:

```
java --module-path "C:\javafx-sdk-21.0.13.1\lib" --add-modules javafx.controls MarksApp
```

Change the path if your JavaFX SDK is in a different folder.

## Data File Format

Each line of `marks.csv` is one record: `RollNo,Name,Subject,Marks`

```
2025DCSBT10001,siva,Java,85.0
2025DCSBT10003,surya,DSA,34.0
```

## Screenshots

**Subject filter**

![Subject filter](screenshots/filter.png)

**Search by name and red fail summary**

![Search](screenshots/search.png)

**Empty field alert**

![Empty field](screenshots/empty-field.png)

**Marks out of range alert**

![Marks range](screenshots/marks-range.png)

**Delete with no selection alert**

![Delete alert](screenshots/delete-alert.png)

## Documentation

The full project report (abstract, design, source code, screenshots and test cases) is in `Java_Micro_Project_Report.docx`.
