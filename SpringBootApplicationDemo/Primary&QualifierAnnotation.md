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

     - Add another service called DefaultPaymentService that implements PaymentService
     - Run the application and observe the output 
            - creditCardService:
            - GPayService:
            - defaultPaymentService::

                          PaymentService (interface) ,has two implementations.
                            |
                            |
                            |
                            |
        ------------------------------------------------------------------------
        |                                             |                         |
        |                                             |                         |
       creditCardService                            gPayService               DefaultPaymentService

      Three beans are the same type, so we need to use @Primary annotation to specify which one to use.

     Add @Primary annotation to DefaultPaymentService
             @Service
            @Primary
            public class DefaultPaymentService implements PaymentService{
            @Override
            public void processPayment(double amount) {
                System.out.println("DefaultPaymentService");
                }
            }
     Running OK AND we didnt pass qualifier in CheckoutService 
     The defaultPaymentService will passed to CheckoutService is used because it is marked as @Primary 

# @Primary vs @Qualifier 
       @Qualifier has the predence  over @Primary 
             @Autowired
            public CheckoutService(@Qualifier("GPayService") PaymentService paymentService) { //
                this.paymentService = paymentService;
            }

# When to use @Primary
     . Use @Primary when you want to designate one of the Beans as the default choice for dependancy injectioon 
          when there are multiple beans of the same type. In thi case DefaultPaymentService is marked as the Primary bean,so whenever
          Spring  needs PaymentService and no @Qualifier is specified, it will inject DefaultPaymentService.
     . Example Usage: In the OrderSrvice, since no @Qualifier is used , Spring will inject the DefaultPaymentService
          due to the @Primary annotations .

                                    
                                      PaymentService (interface) ,has two implementations.
                                        |
                                        |
                                        |
                                        |
        ------------------------------------------------------------------------
        |                               |                                       |
        |                               |                                       |
       creditCardService                gPayService                             DefaultPaymentService

# When to use @Qualifier :
     . Use @Qualifier when you need to specify a particular bean to be injected when there are multiple beans of the
          the same type. It provides more explicit control  over which bean should be used in a particular context.

     . Example Usage: In the CheckoutService, we use @Qualifier("GPayService") annotation ensures that the GPayService bean 
          is injected, even though DefaultPaymentService is marked as @Primary.






