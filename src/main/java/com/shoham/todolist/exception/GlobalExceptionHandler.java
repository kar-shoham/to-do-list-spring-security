package com.shoham.todolist.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler
{
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiError> handleResourceNotFound(RuntimeException ex)
    {
        return new ResponseEntity<>(new ApiError(LocalDateTime.now(), HttpStatus.INTERNAL_SERVER_ERROR.toString(), ex.toString(), ex.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}

@AllArgsConstructor
@Getter
@Setter
class ApiError
{
    LocalDateTime timestamp;
    String status;
    String error;
    String message;
}
