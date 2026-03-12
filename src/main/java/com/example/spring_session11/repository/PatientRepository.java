package com.example.spring_session11.repository;

import com.example.spring_session11.entity.Patient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
@Slf4j
public class PatientRepository {

    private final JdbcTemplate jdbcTemplate;

    public void save(Patient patient) {
        String sql = "INSERT INTO patients (name, age, status) VALUES (?, ?, ?)";
        // Thực thi câu lệnh Insert
        jdbcTemplate.update(sql, patient.getName(), patient.getAge(), patient.getStatus());

        log.debug("Đã lưu thành công dữ liệu xuống DB cho bệnh nhân: {}", patient.getName());
    }
}