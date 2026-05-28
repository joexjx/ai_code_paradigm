package com.example.app.common;

import org.springframework.validation.BindException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(BusinessException.class)
    public Result<Void> handleBusiness(BusinessException exception) {
        return Result.failure(400, exception.getMessage());
    }

    @ExceptionHandler({BindException.class, MethodArgumentNotValidException.class})
    public Result<Void> handleValidation(Exception exception) {
        return Result.failure(400, "validation failed");
    }

    @ExceptionHandler(Exception.class)
    public Result<Void> handleUnknown(Exception exception) {
        return Result.failure(500, "Internal server error");
    }
}
