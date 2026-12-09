
package com.college.student.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.college.student.model.Student;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final List<Student> students = new ArrayList<>();

    @GetMapping
    public List<Student> getAllStudents() {
        return students;
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable int id) {
        for (Student student : students) {
            if (student.getStudentId() == id) {
                return ResponseEntity.ok(student);
            }
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Student not found");
    }

    @GetMapping("/department")
    public List<Student> getStudentsByDepartment(@RequestParam String name) {
        List<Student> result = new ArrayList<>();

        for (Student student : students) {
            if (student.getDepartment().equalsIgnoreCase(name)) {
                result.add(student);
            }
        }

        return result;
    }

    @GetMapping("/search")
    public List<Student> searchStudents(@RequestParam String name) {
        List<Student> result = new ArrayList<>();

        for (Student student : students) {
            if (student.getStudentName().toLowerCase()
                    .contains(name.toLowerCase())) {
                result.add(student);
            }
        }

        return result;
    }

    @GetMapping("/filter")
    public List<Student> filterStudents(@RequestParam double minMarks) {
        List<Student> result = new ArrayList<>();

        for (Student student : students) {
            if (student.getMarks() > minMarks) {
                result.add(student);
            }
        }

        return result;
    }

    @PostMapping
    public ResponseEntity<String> addStudent(@RequestBody Student student) {
        for (Student existingStudent : students) {
            if (existingStudent.getStudentId() == student.getStudentId()) {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body("Student ID already exists");
            }
        }

        students.add(student);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Student added successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateStudent(
            @PathVariable int id,
            @RequestBody Student updatedStudent) {

        for (Student student : students) {
            if (student.getStudentId() == id) {
                student.setStudentName(updatedStudent.getStudentName());
                student.setAge(updatedStudent.getAge());
                student.setGender(updatedStudent.getGender());
                student.setDepartment(updatedStudent.getDepartment());
                student.setEmail(updatedStudent.getEmail());
                student.setMarks(updatedStudent.getMarks());

                return ResponseEntity.ok("Student updated successfully");
            }
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Student not found");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable int id) {
        boolean removed = students.removeIf(
                student -> student.getStudentId() == id);

        if (removed) {
            return ResponseEntity.ok("Student deleted successfully");
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Student not found");
    }

    @GetMapping("/count")
    public Map<String, Integer> countStudents() {
        return Map.of("totalStudents", students.size());
    }

    @GetMapping("/above90")
    public List<Student> getStudentsAbove90() {
        List<Student> result = new ArrayList<>();

        for (Student student : students) {
            if (student.getMarks() > 90) {
                result.add(student);
            }
        }

        return result;
    }

    @GetMapping("/search/department-gender")
    public List<Student> searchByDepartmentAndGender(
            @RequestParam String department,
            @RequestParam String gender) {

        List<Student> result = new ArrayList<>();

        for (Student student : students) {
            if (student.getDepartment().equalsIgnoreCase(department)
                    && student.getGender().equalsIgnoreCase(gender)) {
                result.add(student);
            }
        }

        return result;
    }

    @GetMapping("/topper")
    public ResponseEntity<?> getTopper() {
        if (students.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No students available");
        }

        Student topper = students.get(0);

        for (Student student : students) {
            if (student.getMarks() > topper.getMarks()) {
                topper = student;
            }
        }

        return ResponseEntity.ok(topper);
    }

    @GetMapping("/average")
    public Map<String, Double> getAverageMarks() {
        if (students.isEmpty()) {
            return Map.of("averageMarks", 0.0);
        }

        double total = 0;

        for (Student student : students) {
            total += student.getMarks();
        }

        return Map.of("averageMarks", total / students.size());
    }
}
