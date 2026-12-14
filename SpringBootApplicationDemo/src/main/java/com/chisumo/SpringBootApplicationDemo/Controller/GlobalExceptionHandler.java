package com.chisumo.SpringBootApplicationDemo.Controller;

import com.chisumo.SpringBootApplicationDemo.Entity.ErrorResponse;
import com.chisumo.SpringBootApplicationDemo.Exception.ProductNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<?> handlerProductNotFoundException(ProductNotFoundException exception) {
        ErrorResponse productNotFound = new ErrorResponse(
                LocalDateTime.now(), exception.getMessage(), "Product Not Found ");

        return new ResponseEntity<>(productNotFound, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ArrayIndexOutOfBoundsException.class)
    public ResponseEntity<?> handlerProductNotFoundException(ArrayIndexOutOfBoundsException exception) {
        ErrorResponse productNotFound = new ErrorResponse(
                LocalDateTime.now(), exception.getMessage(), "Product Not Found ");

        return new ResponseEntity<>(productNotFound, HttpStatus.NOT_FOUND);
    }
}
