# Exception Handling in Spring Boot: @ExceptionHandler & @ControllerAdvice Explained
    Strong Mechanism To Handle Exceptions in Spring Boot Application .

# Exception Handler and Controller Advice (API)
        . Traditional way of handling exceptions
        . Exception Handler
        . Need Of Controller Advice and Implementation

# Traditional way of handling exceptions
       try{}catch{}

          @GetMapping("/getProductById/{productId}")
            public ResponseEntity<?> getProductById(@PathVariable("productId") Integer productId) { // <?> generics
        
                try {
                    Product product = productService.findById(productId)
                            .orElseThrow(() -> new ProductNotFoundException(
                                    "Product not found with Id :" + productId)
                            );
                    return ResponseEntity.ok(product);
        
                }catch (ProductNotFoundException e){
                    ErrorResponse productNotFound = new ErrorResponse(
                            LocalDateTime.now(), e.getMessage(), "Product Not Found ");
                    return new ResponseEntity<>(productNotFound, HttpStatus.NOT_FOUND);
                }
            }

        @GetMapping("/getProductByName/{name}")
    public ResponseEntity<?> getProductByName(@PathVariable String name) {

        try {
            Product product = productService.findByName(name)
                    .orElseThrow(() -> new ProductNotFoundException(
                            "Product not found with name" + name)
                    );
            return new ResponseEntity<>(product, HttpStatus.OK);
        }catch (ProductNotFoundException e){
            ErrorResponse productNotFound = new ErrorResponse(
                    LocalDateTime.now(), e.getMessage(), "Product Not Found ");
            return new ResponseEntity<>(productNotFound, HttpStatus.NOT_FOUND);
        }

    }

    NOTE: Do you see what is wrong with the code above? 
        - We have to use the same code block for handling the exception in both methods.WRONG
        - Code duplication is not good practice. We should use a common method to handle the exception.

      The EXCEPTION HANDLER COMES IN

# Exception Handler
    - add exception handler with the controller .
    - create a method to handle the exception in the controller class and add annotation

            @ExceptionHandler(ProductNotFoundException.class)
            public ResponseEntity<?> handlerProductNotFoundException(ProductNotFoundException exception) {
                ErrorResponse productNotFound = new ErrorResponse(
                        LocalDateTime.now(), exception.getMessage(), "Product Not Found ");
        
                return new ResponseEntity<>(productNotFound, HttpStatus.NOT_FOUND);
            }
    Example:
           Our Application
        Client -------> ProductController -------> ProductService -------> ProductRepository ---> Database
        Client <------- ProductController <------- ProductService <------- ProductRepository <--- Database 
        our client<-----exception thrown  <------ (empty )         <------ (empty )  <------      product is empty DB)
        <----------- exceptionHandler - handle by this controller not by API

#  Need Of Controller Advice and Implementation
       Create a new OrderController add the exception but what if you have 100 controllers will create that method
       to each controller ? NO

        WHERE THE CONTROLLER ADVICE COMES INTO PICTURE
        It will centralize the exception handling logic in one place, making it easier to manage and maintain.
        Will have to create a generic class to handle the exception in one place and use it in all the controllers.
        Create a new class GlobalExceptionHandler and add the annotation @ControllerAdvice
                    @ControllerAdvice
                    public class GlobalExceptionHandler {
                    @ExceptionHandler(ProductNotFoundException.class)
                    public ResponseEntity<?> handlerProductNotFoundException(ProductNotFoundException exception) {
                    ErrorResponse productNotFound = new ErrorResponse(
                    LocalDateTime.now(), exception.getMessage(), "Product Not Found ");
                    
                            return new ResponseEntity<>(productNotFound, HttpStatus.NOT_FOUND);
                        }
                    }
        @ControllerAdvice doesnt have @ResponseBody annotation ,You need to add .

                    @ControllerAdvice
                    public class GlobalExceptionHandler {
                    @ExceptionHandler(ProductNotFoundException.class)
                    @ResponseBody
                    public ResponseEntity<?> handlerProductNotFoundException(ProductNotFoundException exception) {
                    ErrorResponse productNotFound = new ErrorResponse(
                    LocalDateTime.now(), exception.getMessage(), "Product Not Found ");
                    
                            return new ResponseEntity<>(productNotFound, HttpStatus.NOT_FOUND);
                        }
                    }

        OR     Being advised to use  @RestControllerAdvice if you are using REST

                    @RestControllerAdvice
                    public class GlobalExceptionHandler {
                    @ExceptionHandler(ProductNotFoundException.class)

                    public ResponseEntity<?> handlerProductNotFoundException(ProductNotFoundException exception) {
                    ErrorResponse productNotFound = new ErrorResponse(
                    LocalDateTime.now(), exception.getMessage(), "Product Not Found ");
                    
                            return new ResponseEntity<>(productNotFound, HttpStatus.NOT_FOUND);
                        }
                    }

        GlobalExceptionHandler , you can add more exceptions inside the generics  controller .
        GlobalExceptionHandler +  RestControllerAdvice = will make more sense to use in REST APIs.

        Example:
           Our Application
        Client -------> ProductController -------> ProductService -------> ProductRepository ---> Database
                        
                        OrderController 
          <----------------------------------- GenericExceptionHandler 
        

       
        

        