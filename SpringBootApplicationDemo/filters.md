# FILTERS IN SPRING BOOT
      Watch Interceptor
      What Are Filters in Spring Boot?
      Understanding the Filter Chain
      Implementing a Custom Filter
      Glimpse of Spring security filters

# What Are Filters in Spring Boot?
    Gate keeper of my application
    They will validate the request and response
        eg Airport - multiple secuurity

                                                                           preHandler         homeController
    Client ---->Embedded Server -->Servlet API ---|>Dispatcher Servelet <--postHandle<------->ApplicationController
     postman /browser                (filter)                              fter Completion    controller3
                                                                           HandlerInterceptor
                                                                           SPRING CORE
    Filter will perform some action eg Loggin , authentication


        
                                                          preHandler        HomeController
    Client ----> LoggingFilter--->Dispatcher Servelet <--postHandle<------->ApplicationController
    postman /browser                (filter)             After Completion   Controller3
                                                         HandlerInterceptor
                                                          Application

# Understanding the Filter Chain
    It's the chain of filters .Which are running in sequencial manners .
                

                      LoggingFilter
    browser           |                                                    preHandler         HomeController
    Client ----> AuthenticationFilter     --------->Dispatcher Servelet <--postHandle<------->ApplicationController
    postman           |                  |                                 After Completion   Controller3
                      Filter3  --------->|                                          HandlerInterceptor
 
                                                                           Application

# Implementing a Custom Filter
    - create Filters PACKAGE

    
# Glimpse of Spring security filters