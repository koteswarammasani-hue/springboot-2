package com.example.demo.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class accountexceptionhandling {

    @ExceptionHandler(RuntimeException.class)
    public String handlerException(RuntimeException ex) {
        return ex.getMessage();
    }
}
