package com.placeme.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class StudentProfileResponse {
    private String branch;
    private Double cgpa;
    private String resumeLink;
    private Integer graduationYear;
    private String phoneNumber;
}