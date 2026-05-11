package com.generation.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Student extends Person implements Evaluation {

    private final List<Course> courses = new ArrayList<>();

    // ApprovedCourses is now part of the program flow.
    // It stores courses approved for this student before enrollment.
    private final Map<String, Course> approvedCourses = new HashMap<>();
    // <courseId, grade>
    private final Map<String, Double> courseGrade = new HashMap<>();

    private double average;

    public Student(String id, String name, String email, Date birthDate) {
        super(id, name, email, birthDate);
    }

    public void enrollToCourse(Course course) {
        //TODO (DONE) implement this method
        // Check if the course DOES NOT exist in courses
        // then we add the course to courses

        if (!courses.contains(course)) {
            courses.add(course);
        }
    }

    // Approve Course for Student
    public void registerApprovedCourse(Course course) {
        approvedCourses.put(course.getCode(), course);
    }

    // Used by Course Menu option 7 before enrollment
    public boolean isCourseApproved(String courseCode) {
        //TODO (DONE) implement this method
        return approvedCourses.containsKey(courseCode);
    }
    // CHALLENGE IMPLEMENTATION
    public String setGrade(String courseId, double score) {
        if (isAttendingCourse(courseId)) {
            courseGrade.put(courseId, score);
            return String.format("Score for course ID: %s is recorded successfully.", courseId);
        }

        return String.format("Student did not take the course ID: %s.", courseId);
    }

    public List<Course> findPassedCourses() {
        //TODO (DONE) implement this method
        List<Course> passedCourses = new ArrayList<>();

        courseGrade.forEach((courseId, grade) -> {
            // find the course by the courseId
            // get the course credit
            // if score is greater than avg of course credit
            // add to the passedCourses
            Course course = findCourseById(courseId);

            if (course != null && grade >= (double) course.getCredits() / 2) {
                passedCourses.add(course);
            }
        });

        return passedCourses;
    }

    public boolean isAttendingCourse(String courseCode) {
        //TODO (DONE) implement this method
        // returns true / false
        return findCourseById(courseCode) != null;
    }

    private Course findCourseById(String courseCode) {
        for (Course course : courses) {
            if (course.getCode().equals(courseCode)) {
                return course;
            }
        }

        return null;
    }

    @Override
    public double getAverage() {
        return average;
    }

    @Override
    public List<Course> getApprovedCourses() {
        //TODO (DONE) implement this method
        return courses;
    }

    @Override
    public String toString() {
        return "Student {" + super.toString() + "}";
    }
}