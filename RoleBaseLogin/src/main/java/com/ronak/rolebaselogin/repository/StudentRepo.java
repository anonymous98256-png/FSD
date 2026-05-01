package com.ronak.rolebaselogin.repository;


import com.ronak.rolebaselogin.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentRepo extends JpaRepository<Student, Long> {
    Optional<Student> findByUsername(String username);
}