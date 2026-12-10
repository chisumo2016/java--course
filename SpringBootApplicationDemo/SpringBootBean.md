# SPRING BEANS AND APPLICATION CONTEXT
     https://www.youtube.com/watch?v=DQbkePm2ims

     - What is Bean
         Is a Java Object managed by Spring Container
     - What is Application Context ?
           Its the backbone of application, will manage the beans eg beens injection, bean dependencies , bean delation and lifecycle of beans.
           Is the actual object which refer to all beans
           Spring IoC Container - is responsible for managing the lifecycle of beans and providing them to the application.
                                  along with the configuration and dependencies of the beans.
                                 Like a  BOX 
           The implementation of Spring IoC Container will be APPLICATION CONTEXT.
           They use interchangebly.

            EXAMPLE

                                  Business Objects (POJO) -  Plain Old Java Object eg Book Object
                                        |
                                        | To convert the POJO into Spring Bean ,provides the configuration metadata to the Spring Container.
                                        |
                                        |
                                        |
     Confguration Metadata--------->The Spring Container the implementation will (Application Context)
       (Annotation based)            ( Application Context )        
                                        |
                                        |
                                    Ready To Use System

        eg   Book.java
              @Service
                public class Book{
                }
       Will store all the beans inside the application.

      - How to create beans
            2 Ways 
              1: @Component , @Repository , @Service , @Controller
                     @Component
                    public class ProductService { // POJO
                        public ProductService(){
                            System.out.println("ProductService");
                        }
                    }

              2: @Bean and @Configuration

                    @Configuration
                    public class PaymentConfig {
                    
                        @Bean
                        public PaymentService creditCardPayment() {
                            return new CreditCardService();
                        }
                    
                        @Bean
                        public PaymentService gpayPaymentService() {
                            return  new GpayService();
                        }
                    }

      - How to check if the beans are present in applications ?
         1) Using Actuators 
             http://localhost:8080/actuator/beans

         2) Using Object of application Context
             You can applicationContext to  fetch/get all beans which are present in application
              ApplicationContext applicationContext = SpringApplication.run(SpringannotationdemoApplication.class, args);
              applicationContext.getBean("creditCardPaymentService");
              applicationContext.getBean("gpayPaymentService");
              System.out.println("content created");
             
             It Manage all the beans which are present in application
             Is the implementation of IoC 
             It is the implementation of Inversion of Control
             It manage all the Beans inside the application .