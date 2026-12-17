package com.chisumo.SpringBootApplicationDemo.Controller;

import com.chisumo.SpringBootApplicationDemo.Dto.OrderRequest;
import com.chisumo.SpringBootApplicationDemo.Entity.ErrorResponse;

import com.chisumo.SpringBootApplicationDemo.Entity.OrderClass;
import com.chisumo.SpringBootApplicationDemo.Exception.ProductNotFoundException;
import com.chisumo.SpringBootApplicationDemo.Service.OrderClassService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderClassService orderClassService;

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
    @PostMapping("/create")
    public ResponseEntity<OrderClass> createOrder(@RequestBody OrderRequest orderRequest) {
        OrderClass orderClass = orderClassService.createOrder(orderRequest);
        return new ResponseEntity<>(orderClass, HttpStatus.CREATED);
    }

    @GetMapping("/getAllOrders")
    public ResponseEntity<List<OrderClass>> getAllOrders() {
        List<OrderClass> orders = orderClassService.getAllOrders();
        return new ResponseEntity<>(orders, HttpStatus.OK);
    }




}
