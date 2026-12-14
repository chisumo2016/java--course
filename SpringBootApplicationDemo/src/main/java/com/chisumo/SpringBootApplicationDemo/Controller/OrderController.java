package com.chisumo.SpringBootApplicationDemo.Controller;

import com.chisumo.SpringBootApplicationDemo.Entity.ErrorResponse;
import com.chisumo.SpringBootApplicationDemo.Exception.ProductNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
public class OrderController {

    @GetMapping("/getOrderByUd/{id}")
    public ResponseEntity<?> getOrder(@PathVariable Integer orderId) {

        throw new ProductNotFoundException("Product for order is not found");
    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<?> handlerProductNotFoundException(ProductNotFoundException exception) {
        ErrorResponse productNotFound = new ErrorResponse(
                LocalDateTime.now(), exception.getMessage(), "Product Not Found ");

        return new ResponseEntity<>(productNotFound, HttpStatus.NOT_FOUND);
    }
}
