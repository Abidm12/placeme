package com.placeme.controller;

import com.placeme.dto.StudentProfileRequest;
import com.placeme.dto.StudentProfileResponse;
import com.placeme.service.StudentProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student/profile")
@RequiredArgsConstructor
public class StudentProfileController {

    private final StudentProfileService studentProfileService;

    @PutMapping
    public ResponseEntity<StudentProfileResponse> createOrUpdateProfile(
            @RequestBody StudentProfileRequest request,
            Authentication authentication
    ) {
        String email = authentication.getName();
        StudentProfileResponse response = studentProfileService.createOrUpdateProfile(email, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<StudentProfileResponse> getProfile(Authentication authentication) {
        String email = authentication.getName();
        StudentProfileResponse response = studentProfileService.getProfile(email);
        return ResponseEntity.ok(response);
    }
}