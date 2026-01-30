package com.example.demo.exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {


//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<String> handleGlobalException(Exception ex) {
//        return new ResponseEntity<>("Something went wrong!", HttpStatus.INTERNAL_SERVER_ERROR);
//    }
//    
//   
//    
//    @ExceptionHandler(ResourceNotFoundException.class)
//    public ResponseEntity<String> handleResourceNotFound(ResourceNotFoundException ex) {
//        System.out.println("Exception caught: " + ex.getMessage());
//        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
//    }
	
	
//	  @ExceptionHandler(ResourceNotFoundException.class)
//	    public ResponseEntity<String> handleResourceNotFound(ResourceNotFoundException ex) {
//	        System.out.println("Exception caught: " + ex.getMessage());
//	        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
//	    }
//
//	    @ExceptionHandler(Exception.class)
//	    public ResponseEntity<String> handleGlobalException(Exception ex) {
//	        return new ResponseEntity<>("Something went wrong!", HttpStatus.INTERNAL_SERVER_ERROR);
//	    }
//    
    
	  @ExceptionHandler(ResourceNotFoundException.class)
	    public ResponseEntity<Map<String, Object>> handleResourceNotFound(ResourceNotFoundException ex) {

	        Map<String, Object> errorDetails = new HashMap<>();
	        errorDetails.put("timestamp", LocalDateTime.now());
	        errorDetails.put("status", HttpStatus.NOT_FOUND.value());
	        errorDetails.put("error", "Not Found");
	        errorDetails.put("message", ex.getMessage());

	        return new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);
	    }

	    @ExceptionHandler(Exception.class)
	    public ResponseEntity<Map<String, Object>> handleGlobalException(Exception ex) {

	        Map<String, Object> errorDetails = new HashMap<>();
	        errorDetails.put("timestamp", LocalDateTime.now());
	        errorDetails.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
	        errorDetails.put("error", "Internal Server Error");
	        errorDetails.put("message", ex.getMessage());

	        return new ResponseEntity<>(errorDetails, HttpStatus.INTERNAL_SERVER_ERROR);
	    }
}
