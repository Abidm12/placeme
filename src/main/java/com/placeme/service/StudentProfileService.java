package com.placeme.service;

import com.placeme.dto.StudentProfileRequest;
import com.placeme.dto.StudentProfileResponse;
import com.placeme.entity.StudentProfile;
import com.placeme.entity.User;
import com.placeme.exception.ResourceNotFoundException;
import com.placeme.repository.StudentProfileRepository;
import com.placeme.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentProfileService {

    private final StudentProfileRepository studentProfileRepository;
    private final UserRepository userRepository;

    public StudentProfileResponse createOrUpdateProfile(String email, StudentProfileRequest request) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        StudentProfile profile = studentProfileRepository.findByUser(user)
                .orElse(StudentProfile.builder().user(user).build());

        profile.setBranch(request.getBranch());
        profile.setCgpa(request.getCgpa());
        profile.setResumeLink(request.getResumeLink());
        profile.setGraduationYear(request.getGraduationYear());
        profile.setPhoneNumber(request.getPhoneNumber());

        StudentProfile saved = studentProfileRepository.save(profile);

        return StudentProfileResponse.builder()
                .branch(saved.getBranch())
                .cgpa(saved.getCgpa())
                .resumeLink(saved.getResumeLink())
                .graduationYear(saved.getGraduationYear())
                .phoneNumber(saved.getPhoneNumber())
                .build();
    }

    public StudentProfileResponse getProfile(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        StudentProfile profile = studentProfileRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Student profile not found"));
        return StudentProfileResponse.builder()
                .branch(profile.getBranch())
                .cgpa(profile.getCgpa())
                .resumeLink(profile.getResumeLink())
                .graduationYear(profile.getGraduationYear())
                .phoneNumber(profile.getPhoneNumber())
                .build();
    }
}