package com.student.model;

import java.util.List;

public class StudentCourses {

    private String rollNo;
    private String name;
    private List<String> courses;

    // Getters and Setters
    public String getRollNo() {
        return rollNo;
    }

    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getCourses() {
        return courses;
    }

    public void setCourses(List<String> courses) {
        this.courses = courses;
    }

    // Print method
    public void print() {
        System.out.println(rollNo + " | " + name + " | courses=" + courses.size());
        for (String c : courses) {
            System.out.println(" - " + c);
        }
    }
}
