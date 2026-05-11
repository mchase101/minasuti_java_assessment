package com.generation;

import com.generation.model.Course;
import com.generation.model.Student;
import com.generation.service.CourseService;
import com.generation.service.StudentService;
import com.generation.utils.PrinterHelper;

import java.text.ParseException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws ParseException {
        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        Scanner scanner = new Scanner(System.in);

        int option = 0;

        do {
            PrinterHelper.showMainMenu();

            try {
                option = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {

                //valid option range is now 1 to 9.
                System.out.println("Invalid option. Please enter a number from 1 to 9.");
                continue;
            }

            switch (option) {
                case 1:
                    registerStudent(studentService, scanner);
                    break;
                case 2:
                    findStudent(studentService, scanner);
                    break;
                case 3:
                    gradeStudent(studentService, scanner);
                    break;

                //option 4 is now Show Students Summary.
                case 4:
                    showStudentsSummary(studentService, scanner);
                    break;

                //option 5 is now Show Student Course Passes.
                case 5:
                    showPassedCourses(studentService, scanner);
                    break;


                //option 6 approves course for student.
                case 6:
                    approveCourseForStudent(studentService, courseService, scanner);
                    break;


                //option 7 enrolls student to course after approval check.
                case 7:
                    enrollStudentToCourse(studentService, courseService, scanner);
                    break;


                //option 8 is now Show Courses Summary.
                case 8:
                    showCoursesSummary(courseService, scanner);
                    break;

                // Option 9 is now Exit.
                case 9:
                    System.out.println("Good bye!");
                    break;

                default:
                    System.out.println("Invalid option. Please enter a number from 1 to 9.");
            }

        } while (option != 9);
    }


   private static void approveCourseForStudent(StudentService studentService, CourseService courseService,
                                                Scanner scanner) {
        System.out.println("Enter student ID:");
        String studentId = scanner.nextLine();

        Student student = studentService.findStudent(studentId);

        if (student == null) {
            System.out.println("Invalid Student ID");
            return;
        }

        System.out.println(student);

        System.out.println("Enter course ID:");
        String courseId = scanner.nextLine();

        Course course = courseService.getCourse(courseId);

        if (course == null) {
            System.out.println("Invalid Course ID");
            return;
        }

        System.out.println(course);

        System.out.println("Approve this course? (Y/N)");
        String approval = scanner.nextLine();

        if (approval.equalsIgnoreCase("Y")) {
            studentService.approveCourse(studentId, course);
            System.out.println("Course " + courseId + " approved for student ID: " + studentId);
        } else {
            System.out.println("Course " + courseId + " is not approved.");
        }
    }

    private static void enrollStudentToCourse(StudentService studentService, CourseService courseService,
                                              Scanner scanner) {
        System.out.println("Enter student ID:");
        String studentId = scanner.nextLine();

        Student student = studentService.findStudent(studentId);

        if (student == null) {
            System.out.println("Invalid Student ID");
            return;
        }

        System.out.println(student);

        System.out.println("Enter course ID:");
        String courseId = scanner.nextLine();

        Course course = courseService.getCourse(courseId);

        if (course == null) {
            System.out.println("Invalid Course ID");
            return;
        }

        System.out.println(course);

       // Student can only enroll if course was approved first using option 6.
        if (!student.isCourseApproved(courseId)) {
            System.out.println("Please approve the Course");
            return;
        }

        courseService.enrollStudent(courseId, student);
        studentService.enrollToCourse(studentId, course);

        System.out.println("Student with ID: " + studentId + " enrolled successfully to " + courseId);
    }

    private static void showCoursesSummary(CourseService courseService, Scanner scanner) {
        courseService.showSummary();
    }

    private static void showStudentsSummary(StudentService studentService, Scanner scanner) {
        studentService.showSummary();
    }

    private static void gradeStudent(StudentService studentService, Scanner scanner) {
        // What do we do if before we grade a student?
        // 1. Ask for the student ID first
        // 1.1. Check whether the student exists
        // 2. Ask for the course ID next
        // 2.1. find whether the student is taking the course
        // 3. What is the grade to assign to the student?
        // 3.1 If the student is taking the course, the student is given the credit (9)

        System.out.println("Enter student ID: ");
        String studentId = scanner.nextLine();

        Student student = studentService.findStudent(studentId);

        if (student != null) {
            System.out.printf("Enter the course ID for student ID (%s): ", studentId);
            String courseId = scanner.nextLine();

            boolean isAttendingCourse = student.isAttendingCourse(courseId);

            if (isAttendingCourse) {
                System.out.printf("Enter the score for course ID (%s): ", courseId);

                double score;
                //added to prevent program crash when user enters non-number for score
                try {
                    score = Double.parseDouble(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid score. Please enter a number between 0 and 9.");
                    return;
                }

                if (score < 0 || score > 9) {
                    System.out.println("Invalid score entry. Please enter a number between 0 and 9.");
                } else {
                    System.out.println(student.setGrade(courseId, score));
                }

            } else {
                System.out.println("Student is not attending this course.");
            }

        } else {
            System.out.println("Student with Id = " + studentId + " not found");
        }
    }

    private static void showPassedCourses(StudentService studentService, Scanner scanner) {
        System.out.println("Enter student ID: ");
        String studentId = scanner.nextLine();

        Student student = studentService.findStudent(studentId);

        if (student != null) {
            System.out.println("Student Found: ");
            System.out.println(student);

        //show the course the student passed
            studentService.showPassedCourses(student);
        } else {
            System.out.println("Student with Id = " + studentId + " not found");
        }
    }

    private static void findStudent(StudentService studentService, Scanner scanner) {
        System.out.println("Enter student ID: ");
        String studentId = scanner.nextLine().trim();

        if (studentId.isEmpty()){
            System.out.println("Student ID cannot be blank.");
            return;
        }

        Student student = studentService.findStudent(studentId);

        if (student != null) {
            System.out.println("Student Found: ");
            System.out.println(student);
        } else {
            System.out.println("Student with Id = " + studentId + " not found");
        }
    }

    private static void registerStudent(StudentService studentService, Scanner scanner) throws ParseException {
        Student student = PrinterHelper.createStudentMenu(scanner);
        studentService.subscribeStudent(student);
    }
}