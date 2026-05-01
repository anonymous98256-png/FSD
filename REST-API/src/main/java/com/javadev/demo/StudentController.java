package com.javadev.demo;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping
    public boolean createStudent(@RequestBody StudentDto request){
        return studentService.createStudent(request);
    }

    @GetMapping
    public List<Student> getAllStudents(){
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id){
        return studentService.getStudent(id);
    }

    @PutMapping("/{id}")
    public boolean putStudent(@PathVariable Long id, @RequestBody StudentDto request){
        return studentService.updateStudent(id, request);
    }

    @PatchMapping("/{id}")
    public boolean patchStudent(@PathVariable Long id, @RequestBody StudentDto request){
        return studentService.patchStudent(id, request);
    }

    @DeleteMapping("/{id}")
    public boolean deleteStudent(@PathVariable Long id){
        return studentService.deleteStudent(id);
    }
}