package com.societyhub;
import java.util.Map;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class Errors {
  @ExceptionHandler(ApiException.class)
  ResponseEntity<?> api(ApiException e) { return ResponseEntity.status(e.status).body(Map.of("error", e.getMessage())); }

  @ExceptionHandler({DataIntegrityViolationException.class, org.springframework.beans.BeansException.class})
  ResponseEntity<?> data(Exception e) {
    return ResponseEntity.badRequest().body(Map.of("error", "Check the values: something is missing, invalid or already used"));
  }
}
