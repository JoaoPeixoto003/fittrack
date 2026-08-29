package com.joaopeixoto.fittrack.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.http.converter.HttpMessageNotReadableException;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

        @ExceptionHandler(ResourceNotFoundException.class)
        public ResponseEntity<Map<String, String>> handleResourceNotFound(
                        ResourceNotFoundException exception) {

                return ResponseEntity
                                .status(HttpStatus.NOT_FOUND)
                                .body(Map.of(
                                                "error", "Not Found",
                                                "message", exception.getMessage()));
        }

        @ExceptionHandler(ResourceAlreadyExistsException.class)
        public ResponseEntity<Map<String, String>> handleResourceAlreadyExists(
                        ResourceAlreadyExistsException exception) {

                return ResponseEntity
                                .status(HttpStatus.CONFLICT)
                                .body(Map.of(
                                                "error", "Conflict",
                                                "message", exception.getMessage()));
        }

        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<Map<String, Object>> handleValidationErrors(
                        MethodArgumentNotValidException exception) {

                Map<String, String> fields = new HashMap<>();

                exception.getBindingResult()
                                .getFieldErrors()
                                .forEach(error -> fields.put(error.getField(), error.getDefaultMessage()));

                Map<String, Object> body = new HashMap<>();
                body.put("error", "Validation failed");
                body.put("fields", fields);

                return ResponseEntity
                                .status(HttpStatus.BAD_REQUEST)
                                .body(body);
        }

        @ExceptionHandler(HttpMessageNotReadableException.class)
        public ResponseEntity<Map<String, String>> handleInvalidJson(
                        HttpMessageNotReadableException exception) {

                return ResponseEntity
                                .status(HttpStatus.BAD_REQUEST)
                                .body(Map.of(
                                                "error", "Bad Request",
                                                "message", "JSON inválido ou dados com formato incorreto."));
        }

        @ExceptionHandler(InvalidTrainingPlanException.class)
        public ResponseEntity<Map<String, String>> handleInvalidTrainingPlan(
                        InvalidTrainingPlanException exception) {

                return ResponseEntity
                                .status(HttpStatus.BAD_REQUEST)
                                .body(Map.of(
                                                "error", "Bad Request",
                                                "message", exception.getMessage()));
        }

        @ExceptionHandler(InvalidWorkoutException.class)
        public ResponseEntity<Map<String, String>> handleInvalidWorkout(
                        InvalidWorkoutException ex) {

                Map<String, String> error = new HashMap<>();

                error.put("error", "Bad Request");
                error.put("message", ex.getMessage());

                return ResponseEntity
                                .status(HttpStatus.BAD_REQUEST)
                                .body(error);
        }

        @ExceptionHandler(InvalidWeightRecordException.class)
        public ResponseEntity<Map<String, String>> handleInvalidWeightRecord(
                        InvalidWeightRecordException ex) {

                Map<String, String> error = new HashMap<>();

                error.put("error", "Bad Request");
                error.put("message", ex.getMessage());

                return ResponseEntity
                                .status(HttpStatus.BAD_REQUEST)
                                .body(error);
        }
}