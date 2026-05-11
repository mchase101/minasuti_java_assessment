# JAVA STUDENT ENROLLMENT SYSTEM - DOCUMENTATION

## Project Description

- Updated structure with separated Student Menu and Course Menu
- `approvedCourses` is part of the current program flow
- Course must be approved before student can enroll
- Option 9 exits the program
- A student cannot enroll in a course unless that course has been approved first.

---

## Correct Flow

1. Option 6 - Approve Course for Student
2. Option 7 - Enroll Student to Course
3. Option 3 - Grade Student
4. Option 5 - Show Student Course Passes

---

## Validation Rule

If the user tries to enroll without approval, expected message is:

```text
Please approve the Course
```

---

## Project Environment

- IDE: IntelliJ IDEA 2026.1.1
- SDK: Amazon Corretto 24.0.2

---

## Files Covered

- `Student.java`
- `StudentService.java`
- `PrinterHelper.java`
- `Main.java`

---

## Current Menu Structure

### Student Menu

1. Register Student
2. Find Student
3. Grade Student
4. Show Students Summary
5. Show Student Course Passes

### Course Menu

6. Approve Course for Student
7. Enroll Student to Course
8. Show Courses Summary

### System

9. Exit
