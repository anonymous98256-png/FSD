package com.javadev.auth.service;

import com.javadev.auth.entity.Student;
import com.javadev.auth.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    StudentRepository studentRepository;

    @Override
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    @Override
    public Student findById(Long id) {
        Optional<Student> optional = studentRepository.findById(id);
        Student student = null;
        if (optional.isPresent()) {
            student = optional.get();
        } else {

            throw new RuntimeException("Student not found");
        }
        return student;
    }

    @Override
    @Transactional
    public Student save(Student student) {
        return studentRepository.save(student);
    }

    @Transactional
    @Override
    public Student update(Long studentId, Student student)
    {
        Student existingStudent = findById(studentId);
        if (existingStudent != null) {
            if (student.getName() != null) {
                existingStudent.setName(student.getName());
            }
            if (student.getEmail() != null) {
                existingStudent.setEmail(student.getEmail());
            }
            if (student.getSemester() != 0) {
                existingStudent.setSemester(student.getSemester());
                if (student.getCity() != null) {
                    existingStudent.setCity(student.getCity());
                }
            }
            if (student.getGender() != null) {
                existingStudent.setGender(student.getGender());
            }
            if (student.getProgram() != null) {
                existingStudent.setProgram(student.getProgram());
            }
        }
        if(existingStudent == null) {
            throw new RuntimeException("Student not found");
        }
        return studentRepository.save(existingStudent);
    }

    @Transactional
    @Override
    public void deleteById(Long id) {
        Student student = findById(id);
        studentRepository.delete(student);
    }
}
