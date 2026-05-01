package com.javadev.auth.restcontroller;

import com.javadev.auth.entity.Student;
import com.javadev.auth.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class StudentController {

    StudentService studentService;

    @GetMapping("/students")
    public List<Student> getStudents() {
        return studentService.findAll();
    }
    @GetMapping("/students/{studentId}")
    Student getStudent(@PathVariable Long studentId) {
        return studentService.findById(studentId);
    }
    @PostMapping("/students")
    Student addStudent(@RequestBody Student student) {
        return studentService.save(student);
    }
    @PatchMapping("/students/{studentId}")
    Student updateStudent(@PathVariable Long studentId, @RequestBody Student student) {
        return studentService.update(studentId, student);
    }
    @DeleteMapping("/students/{studentId}")
    String deleteStudent(@PathVariable Long studentId) {
        studentService.deleteById(studentId);
        return "Student" + studentId;
    }
}
