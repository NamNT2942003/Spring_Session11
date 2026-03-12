package com.example.spring_session11.service;

import com.example.spring_session11.dto.PatientRequest;

public interface PatientService {
    void processNewPatient(PatientRequest request);
}