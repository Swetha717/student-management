//package com.example.student_management.controller;
// package com.example.student_management;

// import org.springframework.stereotype.Service;

// @Service
// public class StudentService {

//     private final Student student;

//     public StudentService(Student student) {
//         this.student = student;
//     }

//     public void showStudent() {
//         student.display();
//     }
// }


package com.example.student_management.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.student_management.StudentData;
import com.example.student_management.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository repository;

    // Constructor Injection
    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    // Get all students
    public List<StudentData> getAllStudents() {
        return repository.findAll();
    }

    // Get student by ID
    public Optional<StudentData> getStudentById(int id) {
        return repository.findById(id);
    }

    // Add student
    public StudentData addStudent(StudentData student) {
        return repository.save(student);
    }

    // Update student
    public Optional<StudentData> updateStudent(
            int id, StudentData updatedStudent) {

        return repository.findById(id).map(student -> {

            student.setName(updatedStudent.getName());
            student.setCourse(updatedStudent.getCourse());

            return student;
        });
    }

    // Delete student
    public boolean deleteStudent(int id) {
        return repository.deleteById(id);
    }
}