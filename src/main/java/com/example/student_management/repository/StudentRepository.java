package com.example.student_management.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.example.student_management.StudentData;

@Repository
public class StudentRepository {

    private final List<StudentData> students =
            new ArrayList<>();

    private int nextId = 3;

    // Constructor: Initial student data
    public StudentRepository() {

        students.add(
            new StudentData(1, "Rahul", "Java")
        );

        students.add(
            new StudentData(2, "Aman", "Python")
        );
    }

    // Get all students
    public List<StudentData> findAll() {
        return students;
    }

    // Find student by ID
    public Optional<StudentData> findById(int id) {

        return students.stream()
                .filter(student -> student.getId() == id)
                .findFirst();
    }

    // Save student
    public StudentData save(StudentData student) {

        student.setId(nextId++);
        students.add(student);

        return student;
    }

    // Delete student
    public boolean deleteById(int id) {

        return students.removeIf(
            student -> student.getId() == id
        );
    }
}