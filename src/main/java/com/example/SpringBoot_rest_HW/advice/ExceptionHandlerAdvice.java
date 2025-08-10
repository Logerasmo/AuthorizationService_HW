package com.example.SpringBoot_rest_HW.advice;

import com.example.SpringBoot_rest_HW.error.InvalidCredentials;
import com.example.SpringBoot_rest_HW.error.UnauthorizedUser;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionHandlerAdvice {

    @ExceptionHandler
    public ResponseEntity<String> icHandler (InvalidCredentials e){
        return new ResponseEntity<>(e.getMessage(), HttpStatus.valueOf(400));
    }

    @ExceptionHandler
    public ResponseEntity<String> uuHandler (UnauthorizedUser e){
        System.out.println(e.getMessage());
        return new ResponseEntity<>(e.getMessage(), HttpStatus.valueOf(401));
    }
}
