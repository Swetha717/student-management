// package com.example.student_management;

// import java.util.ArrayList;
// import java.util.List;

// import org.springframework.web.bind.annotation.DeleteMapping;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.PutMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RestController;

// @RestController
// public class StudentController {

//     // Temporary in-memory storage
//     private List<StudentData> students = new ArrayList<>();

//     // Constructor: Add initial students
//     public StudentController() {
//         students.add(
//             new StudentData(1, "Rahul", "Java")
//         );

//         students.add(
//             new StudentData(2, "Aman", "Python")
//         );
//     }

//     // 1. GET: Get all students
//     @GetMapping("/students")
//     public List<StudentData> getAllStudents() {
//         return students;
//     }

//     // 2. GET: Get student by ID
//     @GetMapping("/students/{id}")
//     public StudentData getStudentById(
//             @PathVariable int id) {

//         for (StudentData student : students) {
//             if (student.getId() == id) {
//                 return student;
//             }
//         }

//         return null;
//     }

//     // 3. POST: Add a new student
//     @PostMapping("/students")
//     public StudentData addStudent(
//             @RequestBody StudentData student) {

//         int newId = students.size() + 1;

//         student.setId(newId);

//         students.add(student);

//         return student;
//     }

//     // 4. PUT: Update student
//     @PutMapping("/students/{id}")
//     public StudentData updateStudent(
//             @PathVariable int id,
//             @RequestBody StudentData updatedStudent) {

//         for (StudentData student : students) {

//             if (student.getId() == id) {

//                 student.setName(updatedStudent.getName());

//                 student.setCourse(updatedStudent.getCourse());

//                 return student;
//             }
//         }

//         return null;
//     }

//     // 5. DELETE: Delete student
//     @DeleteMapping("/students/{id}")
//     public String deleteStudent(@PathVariable int id) {

//         boolean removed = students.removeIf(
//             student -> student.getId() == id
//         );

//         if (removed) {
//             return "Student deleted successfully!";
//         }

//         return "Student not found!";
//     }
// }

package com.example.student_management.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.student_management.StudentData;
import com.example.student_management.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    // Constructor Injection
    public StudentController(StudentService service) {
        this.service = service;
    }

    // GET: All students
    @GetMapping
    public List<StudentData> getAllStudents() {
        return service.getAllStudents();
    }

    // GET: Student by ID
    @GetMapping("/{id}")
    public ResponseEntity<StudentData> getStudentById(
            @PathVariable int id) {

        return service.getStudentById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // POST: Add student
    @PostMapping
    public StudentData addStudent(
            @RequestBody StudentData student) {

        return service.addStudent(student);
    }

    // PUT: Update student
    @PutMapping("/{id}")
    public ResponseEntity<StudentData> updateStudent(
            @PathVariable int id,
            @RequestBody StudentData updatedStudent) {

        return service.updateStudent(id, updatedStudent)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // DELETE: Delete student
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(
            @PathVariable int id) {

        if (service.deleteStudent(id)) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}