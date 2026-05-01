package com.javadev.demo;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    public boolean createStudent(StudentDto request) {
        try {
            Student student = new Student();

            student.setName(request.getName());
            student.setEmail(request.getEmail());
            student.setPassword(request.getPassword());

            studentRepository.save(student);

            return true;
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudent(Long id) {
        return studentRepository.findStudentById(id);
    }

    public boolean updateStudent(Long id, StudentDto request) {
        try {
            Student existing = studentRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));

            existing.setName(request.getName());
            existing.setEmail(request.getEmail());
            existing.setPassword(request.getPassword());

            studentRepository.save(existing);

            return true;
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public boolean patchStudent(Long id, StudentDto request) {
        try {
            Student existing = studentRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));

            if (request.getName() != null) {
                existing.setName(request.getName());
            }
            if (request.getEmail() != null) {
                existing.setEmail(request.getEmail());
            }
            if (request.getPassword() != null) {
                existing.setPassword(request.getPassword());
            }

            studentRepository.save(existing);
            return true;
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public boolean deleteStudent(Long id) {
        try {
            studentRepository.deleteById(id);
            return true;
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
}
