#  Understanding @Primary & @Qualifier Annotations in Spring
    Purpose : To Solves Specific Problem .

        . What is problem ?
        . Solution By Using annotations
        . Use of @Primary & @Qualifier Annotations
        . @Primary vs @Qualifier Annotations
        . When to use @Primary & when to use @Qualifier 

# What is problem 
        Field paymentService in com.chisumo.SpringBootApplicationDemo.Service.CheckoutService 
         required a single bean, but 2 were found:
            - creditCardService:
            - GPayService:

        We're trying to inject the Payment Service, which has Two Implementations.

                @Service
                    public class CheckoutService {
                    
                        @Autowired
                        PaymentService paymentService;
                    
                        public void checkoutOrder(double amount) {
                            paymentService.processPayment(amount);
                            System.out.println("Checkout order for amount " + amount);
                    
                        }
                    }

        Spring Boot is confusing which ONE to inject.

                        PaymentService (interface) ,has two implementations.
                            |
                            |
                            |
                            |
        ----------------------------------------------
        |                                             |
        |                                             |
       creditCardService                            gPayService

        Both of these beans will be of type PaymentService. Bean is confusing which one to inject.
        There two beans of type PaymentService. Spring Boot is confused which one to inject.

        Ouput : Action: Consider marking one of the beans as @Primary, updating the consumer to accept multiple beans, or using @Qualifier to identify the bean that should be consumed



        Example:
           I want the GPayService to be injected. in CheckoutService.java
                  @Service
                public class CheckoutService {
                
                    @Autowired
                    @Qualifier("GPayService")
                    PaymentService paymentService;
                
                    public void checkoutOrder(double amount) {
                        paymentService.processPayment(amount);
                        System.out.println("Checkout order for amount " + amount);
                
                    }
                }

        The above is field Injection BUT what if we want to use constructor injection?
        @Service
            public class CheckoutService {
            
            //    @Autowired
            //    @Qualifier("GPayService")
            private  final PaymentService paymentService;

      @Autowired
    public CheckoutService(@Qualifier("GPayService") PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostConstruct
    public void init() {
       System.out.println("CheckoutService initialized");
    }

    public void checkoutOrder(double amount) {
        paymentService.processPayment(amount);
        System.out.println("Checkout order for amount " + amount);

    }
}









