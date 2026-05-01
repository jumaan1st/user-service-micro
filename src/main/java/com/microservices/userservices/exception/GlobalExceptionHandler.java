package com.microservices.userservices.exception;

import com.microservices.userservices.commonresponse.CommonResponse;
import com.microservices.userservices.exception.customexceptions.UserAlreadyExistsException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<CommonResponse> handleUserAlreadyExistsException(UserAlreadyExistsException ex) {
        return ResponseEntity.ok(
                CommonResponse.builder()
                        .message(ex.getMessage())
                        .isError(true)
                        .data(ex.getData())
                .build()
        );
    }


    @ExceptionHandler(value=Exception.class)
    public ResponseEntity<CommonResponse> handleException(Exception e, HttpServletRequest request) {
        return ResponseEntity.ok(
                CommonResponse.builder()
                        .message(e.getMessage())
                        .isError(true)
                        .build()
        );
    }
}
