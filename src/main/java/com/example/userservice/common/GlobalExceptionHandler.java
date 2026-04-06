package com.example.userservice.common;

import com.example.userservice.utils.JsonData;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    //@ResponseBody
    public <T> JsonData<T> handleException(Exception e) {
        if (e instanceof RuntimeException) {
            log.error("Runtime error:{}", e.getMessage());
            return JsonData.buildCodeAndMessage(-1, "Runtime error: " + e.getMessage(), null);
        } else {
            log.error("Unexpected error：{}", e.getMessage());
            return JsonData.buildCodeAndMessage(-1, "Unexpected error: " + e.getMessage(), null);
        }
    }
}
