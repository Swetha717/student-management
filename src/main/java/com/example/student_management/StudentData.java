package com.example.student_management;
public class StudentData {
    private int id;
    private String name;
    private String course;
    // Default constructor
    public StudentData() {
    }

    // Parameterized constructor
    public StudentData(int id, String name, String course) {
        this.id = id;
        this.name = name;
        this.course = course;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }
}