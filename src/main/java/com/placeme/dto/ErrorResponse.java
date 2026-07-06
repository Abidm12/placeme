package com.placeme.dto;

import lombok.*;

import java.time.Instant;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class ErrorResponse {

    Instant timestamp;
    int status;
    String error;
    String message;

}
