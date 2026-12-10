# CodeAlpha DevOps Internship — Task 3

## Java Application with Gradle

### Project Overview

This project demonstrates how to develop, build, test, and package a Java application using Gradle.

### Technologies Used

- Java Development Kit (JDK) 21
- Gradle 9.9.3
- Gradle Wrapper
- JUnit 5
- Windows PowerShell

### Project Structure

```text
Task_3_Java_Gradle/
├── src/
│   ├── main/java/com/codealpha/App.java
│   └── test/java/com/codealpha/AppTest.java
├── gradle/wrapper/
├── build.gradle
├── settings.gradle
├── gradlew
├── gradlew.bat
├── README.md
└── .gitignore
```

### Features

- Java application with a main entry point
- Gradle build automation
- Automated unit testing with JUnit 5
- Executable JAR generation
- Gradle Wrapper for reproducible builds

### How to Run

Build the project:

```powershell
.\gradlew.bat clean build
```

Run automated tests:

```powershell
.\gradlew.bat test
```

Run the application through Gradle:

```powershell
.\gradlew.bat run
```

Run the generated JAR:

```powershell
java -jar .\build\libs\GradleDevOpsApp-1.0.0.jar
```

### Verification

The project was successfully built and tested using Gradle 9.9.3 and Java 21.

The executable JAR was generated and the application ran successfully.

### Author

CodeAlpha DevOps Internship Project
