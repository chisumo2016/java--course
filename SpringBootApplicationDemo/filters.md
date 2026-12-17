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
        Component
public class LoggingFilter implements Filter {

    @Override
            public void doFilter(
                    ServletRequest servletRequest,
                    ServletResponse servletResponse,
                    FilterChain filterChain) throws IOException, ServletException {
                    //convert servletRequest to HttpServletRequest
                HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
        
                System.out.println("Request URL: " + httpServletRequest.getRequestURI());
        
                filterChain.doFilter(servletRequest, servletResponse);
            }
        }

     Run the application
       Output: Request URL: /weather
    
# Glimpse of Spring security filters
    https://github.com/spring-projects/spring-security/blob/main/web/src/main/java/org/springframework/security/web/authentication/www/BasicAuthenticationFilter.java
    https://github.com/spring-projects/spring-framework/blob/main/spring-web/src/main/java/org/springframework/web/filter/OncePerRequestFilter.java