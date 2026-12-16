# Spring Boot Logging | Configuration, Log Levels, Best Practices
    https://docs.spring.io/spring-boot/reference/features/logging.html
    Agenda
        Logging
        Logback & Log4j Intro
        Logging Levels
        Enable logging using SLF4J annotations

# Logging
      You have two application working in different environments.But suddenly the Production ecom one feature
        stop working but in other setu is working fine .
      Where the LOGGING comes into picture
      We need those logs to find out the issue or investigate what went wrong in production environment once you deploy.
      If one feature is  not working in production environment but in other setu is working fine.

            Example
                                Ecom  application
                                 |
                                 |
                                 |
                                 |
                ....................................
                |                                   |
                |                                   |
                |                                   |
                Production                          Dev/QA/Staging (every is working)
                 (Ecom )                              (Ecom)


# Logback & Log4j Intro
        By default, if you use the starters, Logback is used for logging. 
         2026-12-16T13:48:24.990Z  WARN 91308 --- [SpringBootApplicationDemo] [           main] JpaBaseConfiguration$JpaWebConfiguration : spring.jpa.open-in-view is enabled by default. Therefore, database queries may be performed during view rendering. Explicitly configure spring.jpa.open-in-view to disable this warning
        2026-12-16T13:48:25.131Z  INFO 91308 --- [SpringBootApplicationDemo] [           main] o.s.b.h.a.H2ConsoleAutoConfiguration     : H2 console available at '/h2-console'. Database available at 'jdbc:h2:mem:testdb'
        2026-12-16T13:48:25.154Z  INFO 91308 --- [SpringBootApplicationDemo]
       
         https://logging.apache.org/log4j/2.x/

    Logs coming from Logbacks
    
    Example
        1: Using  slf4j
            import org.slf4j.Logger;
            import org.slf4j.LoggerFactory;

             private static final Logger logger = LoggerFactory.getLogger(BookService.class);
              @Transactional(propagation = Propagation.REQUIRES_NEW ,isolation = Isolation.DEFAULT)
                public Book addBook(Book book) {
                    logger.info("Book added successfully DB");
                    logger.error("Book added successfully DB");
                    logger.warn("Book added successfully DB");
                    logger.debug("Book added successfully DB");
                    logger.trace("Book added successfully DB");
                   return bookRepository.save(book);
                }

        2: @slf4j Annotation
            Comes from lombok
            You dont need this 
                private static final Logger logger = LoggerFactory.getLogger(BookService.class);
    
            Instead of logger we use log
                 @Transactional(propagation = Propagation.REQUIRES_NEW ,isolation = Isolation.DEFAULT)
                public Book addBook(Book book) {
                    log.info("Book added successfully DB");
                    log.error("Book added successfully DB");
                    log.warn("Book added successfully DB");
                    log.debug("Book added successfully DB");
                    log.trace("Book added successfully DB");
                   return bookRepository.save(book);
                }

       
        
# Logging Levels
     Level 
       FATAL                    HIGH
       ERROR                    HIGH
       WARN                     MEDIUM
       INFO                     NORMAL
       DEBUG                    NORMAL
       TRACE                    NORMAL

     Is like TAGS
       

# Enable logging using SLF4J annotations
     You can define with  application.properties
        
            # LOGGING , debug, info, warn, error
                 logging.level.root=INFO

            @Transactional(propagation = Propagation.REQUIRES_NEW ,isolation = Isolation.DEFAULT)
                public Book addBook(Book book) {
                    log.info("Book added successfully DB");
                    log.error("Book added successfully DB");
                    log.warn("Book added successfully DB");
                    log.debug("Book added successfully DB");
                    log.trace("Book added successfully DB");
                   return bookRepository.save(book);
                }

            logging.level.com.chisumo.SpringBootApplicationDemo.Service=trace