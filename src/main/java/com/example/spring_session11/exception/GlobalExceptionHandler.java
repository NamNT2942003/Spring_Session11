package com.example.spring_session11.exception;

import com.example.spring_session11.dto.ApiResponseError;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    // Bắt toàn bộ các lỗi chung chung nhất (Exception.class)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponseError> handleGlobalException(Exception e) {

        // 1. GHI LOG CHO DEVELOPER
        // Truyền thẳng object 'e' vào tham số thứ 2 của log.error
        // SLF4J sẽ tự động in toàn bộ Stack Trace (dòng code gây lỗi) ra Console/File
        log.error("Lỗi hệ thống xảy ra: ", e);

        // 2. TRẢ VỀ CHO CLIENT
        // Đóng gói một thông báo chung chung, lịch sự, tuyệt đối không nối chuỗi e.getMessage() vào đây
        ApiResponseError errorResponse = new ApiResponseError(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Hệ thống đang bận hoặc gặp sự cố. Vui lòng thử lại sau!",
                System.currentTimeMillis()
        );

        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}