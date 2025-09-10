package com.bikebuilder.bikebuilderexceptionstarter;

import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CustomException.class)
    public ResponseEntity<Map<String, Object>> handleCustomException(CustomException ex) {
        return ResponseEntity.status(ex.getStatus())
            .body(Map.of(
                "message", ex.getMessage(),
                "code", ex.getStatus()
            ));
    }
}
