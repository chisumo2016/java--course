# Customizing The Nature of a Bean in LifeCycle
     https://docs.spring.io/spring-framework/reference/core/beans/factory-nature.html

      . What are Custom Actions while Bean Creation
      . Inteface to customize Bean Nature (Traditional Approach)
          . InitalizationBean
          . DisposableBean
      . @PostConstruct and @PreDestroy annotation

# What are Custom Actions while Bean Creation
    . Let the bean perform certain actions upon creation/initialization and destruction of your beans .
    . Perform Actions After Bean Creation.
    . Perform Actions Before Destroying Bean.

       Diagram
                        Business Object
                            (POJO)
                               |   |↓
                               |   |
                               |   |
                               |   |
                               |   |
                               |   |↓
    Configuration
    Metadata   ---------->The Spring Container (ApplicationContext) (Bean will created here)
    Annotations
                                |
                                |↓
                                |↓
                                |
                                |
                                |
                                |
                                |   
                        Ready To Use System
    Initialization after creating the bean  
    Before destroying the bean  we realease some connection

    Let modify our Diagram Life Cycle Of The Beans

                             Business Object
                            (POJO)
                               |   |↓
                               |   |
                               |   |
                               |   |
                               |   |
                               |   |↓
    Configuration           Star Spring Container 
    Metadata   ---------->  Bean Creation (@ComponentScan)
    (Annotations )          Dependency Injection
                                |
                                |
                                |↓
                                |↓
                      (Custom Action After Creating a  Beans)
                                |↓
                                |
                                |
                                | ↓  
                        Ready To Use System----->(Custom Action Before destroying Beans)---->Bean Destroyed ----------->Application Stop

# Interface to customize Bean Nature (Traditional Approach)
    . InitializingBean
         public class ProductService implements InitializingBean {
            @Override
            public void afterPropertiesSet() throws Exception {
                System.out.println("InitializingBean");
            }

    . DisposableBean
          public class ProductService implements InitializingBean , DisposableBean{
             @Override
            public void destroy() throws Exception {
                System.out.println("destroy");
            }
    When you run the application , the detsroy message will not printed . The bean is destroyed when the application context is closed.
    eg db connection , flushing  , garbage collection


# @PostConstruct and @PreDestroy annotation
        https://docs.spring.io/spring-framework/reference/core/beans/annotation-config/postconstruct-and-predestroy-annotations.html

        The JSR-250 @PostConstruct and @PreDestroy annotations are generally considered best practice 
        for receiving lifecycle callbacks in a modern Spring application. Using these annotations means 
        that your beans are not coupled to Spring-specific interfaces. For details, 
        see Using @PostConstruct and @PreDestroy.

                                Diagram
                        Business Object
                            (POJO)
                               |   |↓
                               |   |
                               |   |
                               |   |
                               |   |
                               |   |↓
    Configuration
    Metadata   ---------->The Spring Container (ApplicationContext) (Bean will created here)
    Annotations
                                |
                                |↓
                                |↓
                                |
                                |
                                |
                                |
                                |   
                        Ready To Use System
    Initialization after creating the bean  
    Before destroying the bean  we realease some connection

    Let modify our Diagram Life Cycle Of The Beans

                             Business Object
                            (POJO)
                               |   |↓
                               |   |
                               |   |
                               |   |
                               |   |
                               |   |↓
    Configuration           Star Spring Container 
    Metadata   ---------->  Bean Creation (@ComponentScan)
    (Annotations )          Dependency Injection
                                |
                                |
                                |↓
                                |↓
                         (@PostConstruct)
                                |↓
                                |
                                |
                                | ↓  
                        Ready To Use System----->(@PreDestroy)---->Bean Destroyed ----->Application Stop
        
            @PostConstruct
            public void init() {
                System.out.println("Init steps after ProductService created");
            }

            @PreDestroy
            public void destroy() {
                System.out.println("Destroy steps before ProductService destroyed");
            }   

    But the destroy will not be called ?why? The application is not stopped.
                
	public static void main(String[] args) {
		ConfigurableApplicationContext applicationContext = SpringApplication.run(SpringBootApplicationDemoApplication.class, args);

		System.out.println("content created");

		applicationContext.close()https://www.youtube.com/watch?v=KxWh70Xr35c