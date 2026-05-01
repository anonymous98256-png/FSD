package com.ronak.rolebaselogin.controller;


import com.ronak.rolebaselogin.dto.LoginRequest;
import com.ronak.rolebaselogin.dto.SignUpRequest;
import com.ronak.rolebaselogin.entity.Student;
import com.ronak.rolebaselogin.entity.Teacher;
import com.ronak.rolebaselogin.repository.StudentRepo;
import com.ronak.rolebaselogin.repository.TeacherRepo;
import com.ronak.rolebaselogin.security.CustomUserDetails;
import com.ronak.rolebaselogin.security.JwtGenerator;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final StudentRepo studentRepo;
    private final TeacherRepo teacherRepo;
    private final PasswordEncoder encoder;
    private final JwtGenerator jwt;

    public AuthController(StudentRepo s, TeacherRepo t, PasswordEncoder e, JwtGenerator j) {
        studentRepo = s;
        teacherRepo = t;
        encoder = e;
        jwt = j;
    }

    @PostMapping("/student/login")
    public ResponseEntity<?> studentLogin(@RequestBody LoginRequest req) {
        Student s = studentRepo.findByUsername(req.getUsername())
                .orElseThrow(() -> new RuntimeException("Student not found"));

        if (!encoder.matches(req.getPassword(), s.getPassword()))
            throw new RuntimeException("Invalid password");

        return ResponseEntity.ok(jwt.generate(
                new CustomUserDetails(s.getId(), s.getUsername(), s.getPassword(), "STUDENT")
        ));
    }

    @PostMapping("/teacher/login")
    public ResponseEntity<?> teacherLogin(@RequestBody LoginRequest req) {
        Teacher t = teacherRepo.findByUsername(req.getUsername())
                .orElseThrow(() -> new RuntimeException("Teacher not found"));

        if (!encoder.matches((req.getPassword()), t.getPassword()))
            throw new RuntimeException("Invalid password");

        return ResponseEntity.ok(jwt.generate(
                new CustomUserDetails(t.getId(), t.getUsername(), t.getPassword(), "TEACHER")
        ));
    }
    @PostMapping("/student/signup")
    public ResponseEntity<?> studentSignup(@RequestBody SignUpRequest request) {

        if (studentRepo.findByUsername(request.getUsername()).isPresent()) {
            return ResponseEntity
                    .badRequest()
                    .body("Student username already exists");
        }

        Student student = new Student();
        student.setUsername(request.getUsername());
        student.setPassword(encoder.encode(request.getPassword()));

        studentRepo.save(student);

        // optional: auto-login after signup
        CustomUserDetails userDetails =
                new CustomUserDetails(
                        student.getId(),
                        student.getUsername(),
                        student.getPassword(),
                        "STUDENT"
                );

        String token = jwt.generate(userDetails);

        return ResponseEntity.ok(token);
    }

    @PostMapping("/teacher/signup")
    public ResponseEntity<?> teacherSignup(@RequestBody SignUpRequest request) {

        if (teacherRepo.findByUsername(request.getUsername()).isPresent()) {
            return ResponseEntity
                    .badRequest()
                    .body("Teacher username already exists");
        }

        Teacher teacher = new Teacher();
        teacher.setUsername(request.getUsername());
        teacher.setPassword(encoder.encode(request.getPassword()));

        teacherRepo.save(teacher);

        // optional: auto-login after signup
        CustomUserDetails userDetails =
                new CustomUserDetails(
                        teacher.getId(),
                        teacher.getUsername(),
                        teacher.getPassword(),
                        "TEACHER"
                );

        String token = jwt.generate(userDetails);

        return ResponseEntity.ok(token);
    }


}
