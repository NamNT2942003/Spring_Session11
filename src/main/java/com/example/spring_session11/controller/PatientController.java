package com.example.spring_session11.controller;

import com.example.spring_session11.dto.PatientRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/patients")
@Slf4j
public class PatientController {

    @PostMapping
    public String addPatient(@RequestBody PatientRequest request) {
        // Log info để track lại payload request gửi lên
        log.info("Nhận request thêm bệnh nhân: {}", request);

        // Xử lý logic và ghi log tương ứng
        if (request.getAge() > 120) {
            log.warn("Cảnh báo: Tuổi của bệnh nhân '{}' là {}. Vượt quá ngưỡng logic (> 120)!",
                    request.getName(), request.getAge());
            return "Dữ liệu tuổi không hợp lệ, vui lòng kiểm tra lại!";
        }

        log.info("Đã tiếp nhận thành công bệnh nhân: {}", request.getName());

        // TODO: Gọi Service để xử lý nghiệp vụ tiếp theo ở đây

        return "Yêu cầu đã được xử lý thành công!";
    }
}