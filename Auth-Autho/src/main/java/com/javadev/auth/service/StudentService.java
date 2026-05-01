package com.javadev.auth.service;

import com.javadev.auth.entity.Student;

import java.util.*;

public interface StudentService {
    List<Student> findAll();
    Student findById(Long id);
    Student save(Student student);
    Student update(Long studentId, Student student);
    void deleteById(Long id);
}
