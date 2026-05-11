package com.generation.utils;

import com.generation.model.Student;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class PrinterHelper {

    public static void showMainMenu() {
        System.out.println("|--------------------------------|");
        System.out.println("| Welcome to StudentGen          |");
        System.out.println("|--------------------------------|");

        //Menu is now separated into Student Menu and Course Menu.
        System.out.println("| Student Menu                   |");
        System.out.println("| . 1 Register Student           |");
        System.out.println("| . 2 Find Student               |");
        System.out.println("| . 3 Grade Student              |");
        System.out.println("| . 4 Show Students Summary      |");
        System.out.println("| . 5 Show Student Course Passes |");

        System.out.println("|--------------------------------|");
        System.out.println("| Course Menu                    |");
        System.out.println("| . 6 Approve Course for Student |");
        System.out.println("| . 7 Enroll Student to Course   |");
        System.out.println("| . 8 Show Courses Summary       |");

        System.out.println("|--------------------------------|");
        System.out.println("| . 9 Exit                       |");
        System.out.println("|--------------------------------|");
        System.out.println("Select 1 option:");
    }

    public static Student createStudentMenu(Scanner scanner) throws ParseException {
        System.out.println("|-------------------------------------|");
        System.out.println("| . 1 Register Student                |");
        System.out.println("|-------------------------------------|");

        System.out.println("| Enter student name:                 |");
        String name = scanner.nextLine();

        System.out.println("| Enter student ID:                   |");
        String id = scanner.nextLine();

        System.out.println("| Enter student email:                |");
        String email = scanner.nextLine();

        //TODO (DONE) validate date format and catch exception to avoid crash
        //If the user enters a value that is NOT a date (try/catch)
        //Ask the user for a valid value
        DateFormat formatter = new SimpleDateFormat("MM/dd/yyyy");
        formatter.setLenient(false);

        Date birthDate;

        while (true) {
            System.out.println("| Enter student birth date(MM/dd/yyyy)|");
            String inputDate = scanner.nextLine();

            try {
                birthDate = formatter.parse(inputDate);
                break;
            } catch (ParseException e) {
                System.out.println("Date format is invalid.");
            }
        }

        System.out.println("|-------------------------------------|");

        Student student = new Student(id, name, email, birthDate);

        System.out.println("Student Successfully Registered! ");
        System.out.println(student);

        return student;
    }
}