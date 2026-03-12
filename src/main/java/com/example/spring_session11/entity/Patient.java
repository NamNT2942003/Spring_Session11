package com.example.spring_session11.entity;

import lombok.Data;

@Data
public class Patient {
    private Long id;
    private String name;
    private int age;
    private String status; // Ví dụ: NORMAL, EMERGENCY
}