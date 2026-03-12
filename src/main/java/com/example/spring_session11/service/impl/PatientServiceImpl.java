package com.example.spring_session11.service.impl;

import com.example.spring_session11.dto.PatientRequest;
import com.example.spring_session11.entity.Patient;
import com.example.spring_session11.repository.PatientRepository;
import com.example.spring_session11.service.PatientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    @Override
    public void processNewPatient(PatientRequest request) {
        log.info("Đang kiểm tra và phân loại hồ sơ cho: {}", request.getName());

        Patient patient = new Patient();
        patient.setName(request.getName());
        patient.setAge(request.getAge());

        // Logic nghiệp vụ giả lập: Nếu tuổi > 80 hoặc có keyword khẩn cấp thì phân loại Cấp Cứu
        if (request.getAge() > 80) {
            patient.setStatus("EMERGENCY");
            // Ghi log ERROR -> Sẽ bị tóm bởi Appender EMERGENCY_FILE và chui vào file emergency.log
            log.error("[CẤP CỨU] Bệnh nhân {} ({} tuổi) cần được chăm sóc đặc biệt ngay lập tức!",
                    request.getName(), request.getAge());
        } else {
            patient.setStatus("NORMAL");
            // Ghi log INFO -> Sẽ chỉ hiện trên Console, KHÔNG vào file emergency.log
            log.info("Bệnh nhân {} có chỉ số bình thường.", request.getName());
        }

        // Gọi DB lưu dữ liệu
        patientRepository.save(patient);
    }
}