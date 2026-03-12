package com.example.spring_session11.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ApiResponseError {
    private int status;
    private String message;
    private long timestamp;
}