package com.myapp.jwipractice.exception;                                 // Line 1

import com.myapp.jwipractice.dto.ErrorResponseDTO;                       // Line 2
import org.springframework.http.ResponseEntity;                   // Line 3
import org.springframework.validation.FieldError;                 // Line 4
import org.springframework.web.bind.MethodArgumentNotValidException; // Line 5
import org.springframework.web.bind.annotation.ExceptionHandler;  // Line 6
import org.springframework.web.bind.annotation.RestControllerAdvice; // Line 7

import java.util.HashMap;                                         // Line 8
import java.util.Map;                                             // Line 9

@RestControllerAdvice                                             // Line 11
public class GlobalException {                             // Line 12



    @ExceptionHandler(MethodArgumentNotValidException.class)      // Line 31
    public ResponseEntity<Map<String, String>> handleValidation(
            MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();

        for (FieldError fieldError : ex.getBindingResult().getFieldErrors()) { // Line 37
            errors.put(fieldError.getField(),                     // Line 38
                    fieldError.getDefaultMessage());           // Line 39
        }

        return ResponseEntity.status(400).body(errors);           // Line 42
    }

    @ExceptionHandler(Exception.class)                            // Line 45
    public ResponseEntity<ErrorResponseDTO> handleEverythingElse(
            Exception ex) {

        return ResponseEntity
                .status(500)
                .body(new ErrorResponseDTO(500, "Something went wrong"));
    }
}