# Mastering @Aspect Annotation & Spring AOP
     https://docs.spring.io/spring-framework/reference/core/aop.html
        .  Aspect Oriented Programming (Spring AOP)
        .  Terminology in AOP
        .  AOP Proxies
        .  Pointcut Expression
            - Before
            - After
            - Around
        . Pointcut Designators

# Aspect Oriented Programming (Spring AOP)
    Enable cross cutting concerns in Spring applications.Thing we do apart from business logic.
        eg debugging, logging, security, transaction management, etc.

    Example
        Class A -----------------------> Class B
                                         Methods
                                            - Bussiness Logic
                                            - Logging 
# Terminology in AOP
    https://docs.spring.io/spring-framework/reference/core/aop.html
    Aspect - simple class that encapsulates cross cutting concerns.
    Joint point - method invocation/execution
    Advice - action taken by aspect at join point.

          Example
                

        Class A ------------> Class AOP---------------------> Class B
                              MethodsAspect  (advise)          MethodOfClassB  (join point)
                                \\logging                        \\Bussiness Logic

        Before or After we're going to call this   MethodsAspect

    Pointcut - will define which methods we want to apply the aspect to.eg method or class

# AOP Proxies
        https://docs.spring.io/spring-framework/reference/core/aop/introduction-proxies.html
        https://docs.spring.io/spring-framework/reference/core/aop/proxying.html#aop-understanding-aop-proxies
        It's an object that acts as a proxy for another object.
        Spring AOP is proxy-based.

        Example
                  public class SimplePojo implements Pojo {

                    public void foo() {
                        // this next method invocation is a direct call on the 'this' reference
                        this.bar();
                    }
                
                    public void bar() {
                        // some logic...
                    }
                }

        Main.class
                public class Main {

                public static void main(String[] args) {
                    Pojo pojo = new SimplePojo();
                    // this is a direct method call on the 'pojo' reference
                    pojo.foo();
                }
            }

                Calling Code
                |   |   pojo.foo();
                |   |
                |   |
                |---|--------------->foo() on the proxy
                |   |
                Plain Object ---------> then foo() on the object

            public class Main {

	public static void main(String[] args) {
		ProxyFactory factory = new ProxyFactory(new SimplePojo());
		factory.addInterface(Pojo.class);
		factory.addAdvice(new RetryAdvice());

		Pojo pojo = (Pojo) factory.getProxy();
		// this is a method call on the proxy!
		pojo.foo();
	 }
    }

      The proxy can delegate to all of the interceptors (advice) that are relevant to that particular method call.
                                            Class AOP
                                                MethodAspect
                                                  //logging
                                                |       |
                                                |       |
                                                |       |
                                                |       |

    Class A (ProductController) -------------------------> Class B (service)
                                                    PROXY
                                                     MethodOfClassB  (join point)
                                                     \\Bussiness Logic

                                Proxy will call MethodAspect (Class AOP) if its there will be invoked to class B

    Types of AOP:
           .  JDK dynamic proxies : Business objects that implement an interface.
           .  CGLIB proxies : is used if a business object does not implement an interface. 

# Pointcut Expression
    https://docs.spring.io/spring-framework/reference/core/aop/ataspectj.html
    @Configuration
    @EnableAspectJAutoProxy
    public class ApplicationConfiguration {
    }

    In springBoot Application @SpringBootApplication as the  @EnableAspectJAutoProxy

    . Declaring Pointcut Expression
        https://docs.spring.io/spring-framework/reference/core/aop/ataspectj/at-aspectj.html
        @Aspect
        public class NotVeryUsefulAspect {
        }

    https://docs.spring.io/spring-framework/reference/core/aop/ataspectj/advice.html
    https://docs.spring.io/spring-framework/reference/core/aop/ataspectj/pointcuts.html (Supported Pointcut Designators)

    eg
      1:  @Before
            @Component
            @Aspect
            public class LoggingAspect {
            
                @Before("execution(* com.chisumo.SpringBootApplicationDemo.Service.ProductService.addProduct(..))")
                public void log() {
                    System.out.println("Aspect log called");
                }
            }

      2:  @After

             @Component
             @Aspect
            public class LoggingAspect {
            
                @After("execution(* com.chisumo.SpringBootApplicationDemo.Service.ProductService.addProduct(..))")
                public void log() {
                    System.out.println("Aspect log called");
                }
            }

      3 . * all methods in ProductService
             @Component
             @Aspect
            public class LoggingAspect {

                @After("execution(* com.chisumo.SpringBootApplicationDemo.Service.ProductService.*(..))")
                public void log() {
                    System.out.println("Aspect log called");
                }
            }

      4 . * all class
             @Component
             @Aspect
            public class LoggingAspect {

                @After("execution(* com.chisumo.SpringBootApplicationDemo.Service.*.*(..))")
                public void log() {
                    System.out.println("Aspect log called");
                }
            }

      5 . Around
            @Component
            @Aspect
            public class LoggingAspect {
            
                @Around("execution(* com.chisumo.SpringBootApplicationDemo.Service.*.*(..))")
                public Object log(ProceedingJoinPoint joinPoint) throws Throwable{
                    
                    System.out.println("Aspect log called");
                        /*method / joint point call **/
                    Object result = joinPoint.proceed(); //invocation of the method
                    System.out.println("Aspect after log called");
            
                    return result;
                }
            }

    Declaring the Pointcut (NAMED POINTCUT)
        https://docs.spring.io/spring-framework/reference/core/aop/ataspectj/pointcuts.html
    on top of advice
        @Pointcut("execution(* transfer(..))") // the pointcut expression
        private void anyOldTransfer() {}

        exemple
                @Component
                @Aspect
                public class LoggingAspect {
                
                    @Pointcut("execution(*com.chisumo.SpringBootApplicationDemo.Service.*.*(..))") // the pointcut expression
                    private void anyOldTransfer() {}
                
                    @Around("anyOldTransfer()")
                    public Object log(ProceedingJoinPoint joinPoint) throws Throwable{
                
                        System.out.println("Aspect log called");
                            /*method / joint point call **/
                        Object result = joinPoint.proceed();
                        System.out.println("Aspect after log called");
                
                        return result;
                    }
                }
# Pointcut Designators
        1 : execution
        2 : within : used in respective method class
                @Pointcut("within(com.chisumo.SpringBootApplicationDemo.Service.ProductService)") // the pointcut expression
                    private void anyOldTransfer() {}
                
                    @Around("anyOldTransfer()")
                    public Object log(ProceedingJoinPoint joinPoint) throws Throwable{
                
                        System.out.println("Aspect log called");
                            /*method / joint point call **/
                        Object result = joinPoint.proceed();
                        System.out.println("Aspect after log called");
                
                        return result;
                    }
        3 : @within
                    @@Pointcut("@within(org.springframework.stereotype.Service")  // the pointcut expression
                    private void anyOldTransfer() {}
                
                    @Around("anyOldTransfer()")
                    public Object log(ProceedingJoinPoint joinPoint) throws Throwable{
                
                        System.out.println("Aspect log called");
                            /*method / joint point call **/
                        Object result = joinPoint.proceed();
                        System.out.println("Aspect after log called");
                
                        return result;
                    }
        4 : annonation
                    @Pointcut("@annotation(org.springframework.web.bind.annotation.PostMapping)") // the pointcut expression
                    private void anyOldTransfer() {}
                
                    @Around("anyOldTransfer()")
                    public Object log(ProceedingJoinPoint joinPoint) throws Throwable{
                
                        System.out.println("Aspect log called");
                            /*method / joint point call **/
                        Object result = joinPoint.proceed();
                        System.out.println("Aspect after log called");
                
                        return result;
                    }
        5 : target
                            @Pointcut("target(org.springframework.Service.ProductService)") // the pointcut expression
                            private void anyOldTransfer() {}
                        
                            @Around("anyOldTransfer()")
                            public Object log(ProceedingJoinPoint joinPoint) throws Throwable{
                        
                                System.out.println("Aspect log called");
                                    /*method / joint point call **/
                                Object result = joinPoint.proceed();
                                System.out.println("Aspect after log called");
                        
                                return result;
                            }
        6 : @target
                       @Pointcut("@target(org.springframework.stereotype.Service)") // the pointcut expression
                        private void anyOldTransfer() {}
                    
                        @Around("anyOldTransfer()")
                        public Object log(ProceedingJoinPoint joinPoint) throws Throwable{
                    
                            System.out.println("Aspect log called");
                                /*method / joint point call **/
                            Object result = joinPoint.proceed();
                            System.out.println("Aspect after log called");
                    
                            return result;
                        }

           NOTE : all statrt with @ will work with annotations  AND REST THEM will work on CLASSES.

        Use && to combine multiple pointcuts.
                @Component
                @Aspect
                public class LoggingAspect {
                
                    @Pointcut("target(org.springframework.stereotype.Service) && @annotation(com.chisumo.SpringBootApplicationDemo.Service)") // the pointcut expression
                    private void anyOldTransfer() {}
                
                    @Around("anyOldTransfer()")
                    public Object log(ProceedingJoinPoint joinPoint) throws Throwable{
                
                        System.out.println("Aspect log called");
                            /*method / joint point call **/
                        Object result = joinPoint.proceed();
                        System.out.println("Aspect after log called");
                
                        return result;
                    }
                }


            


        
                                
                                          




















