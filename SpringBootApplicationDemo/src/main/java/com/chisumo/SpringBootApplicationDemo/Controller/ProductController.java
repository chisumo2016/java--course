package com.chisumo.SpringBootApplicationDemo.Controller;

import com.chisumo.SpringBootApplicationDemo.Entity.ErrorResponse;
import com.chisumo.SpringBootApplicationDemo.Entity.Product;
import com.chisumo.SpringBootApplicationDemo.Exception.ProductNotFoundException;
import com.chisumo.SpringBootApplicationDemo.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    @Autowired
    ProductService productService;

    @GetMapping("/getProductById/{productId}")
    public ResponseEntity<?> getProductById(@PathVariable("productId") Integer productId) { // <?> generics

            Product product = productService.findById(productId)
                    .orElseThrow(() -> new ProductNotFoundException(
                            "Product not found with Id :" + productId)
                    );
            return ResponseEntity.ok(product);

    }

    @GetMapping("/getProductByName/{name}")
    public ResponseEntity<?> getProductByName(@PathVariable String name) {
              Product product = productService.findByName(name)
                      .orElseThrow(() -> new ProductNotFoundException(
                              "Product not found with name" + name)
                      );
              return new ResponseEntity<>(product, HttpStatus.OK);
    }


    @PostMapping("/addProduct")
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {

        Product createdProduct = productService.addProduct(product);
        System.out.println("addProductController");
        return new ResponseEntity<>(createdProduct, HttpStatus.OK);
    }

//    @ExceptionHandler(ProductNotFoundException.class)
//    public ResponseEntity<?> handlerProductNotFoundException(ProductNotFoundException exception) {
//        ErrorResponse productNotFound = new ErrorResponse(
//                LocalDateTime.now(), exception.getMessage(), "Product Not Found ");
//
//        return new ResponseEntity<>(productNotFound, HttpStatus.NOT_FOUND);
//    }
}
