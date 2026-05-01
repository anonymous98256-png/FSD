package com.ronak.rolebaselogin.controller;

import com.ronak.rolebaselogin.security.CustomUserDetails;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @GetMapping("/student/getStudent")
    public ResponseEntity<?> getStudent(){
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();
        return ResponseEntity.ok(customUserDetails);
    }

    @GetMapping("/teacher/getteacher")
    public ResponseEntity<?> getTeacher(){
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();
        return ResponseEntity.ok(customUserDetails);
    }
}
