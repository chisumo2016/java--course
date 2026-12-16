# Spring Transactions and @Transactional Annotations

    Critical Operations or Code Sections
    Code segments where share resources are being accessed and modified
     {
        Read Hotell Room With ID 1
           if RoomStatus is Available
              update to booked
     }
     When multiple requests try to access this critical sectin, data inconsistency can occur.

        Beb
        Ben ---------book a flight----->plane
        Babu
        Everyone wants to book a window seat with ID 1

     WHAT IS THE SOLUTION TO THIS PROBLEM? IS TRANSACTION

# TRANSACTION
    Helps to achieve ACID properties
    
     A (Atomicity)
        Ensures all operations are completed successfully.If any operation fails then entire transaction is rolled back.
            
            Ben ------------> Bank ($) -------------> Paul
            Initiated a transaction of $100 will debited from Ben's account and credited to Paul's account.
            Request went to bank server and bank transfer to paul's account. But ERRO
                Ben ------------> Bank ($) -------X------> Paul
                Money never transferred to Paul's account.
                Transaction is rolled back and Ben's account is not debited.

     C (Consistency)
        Ensures the DB state before and after transaction is consistent.
             Ben ------------> Bank ($) -------X------> Paul

     I (Isolation)
        Ensures that, if multiple transactions are running in parallel, they do not interfere with each other.

     D (Durability)
        Ensures that committed transaction will never be lost despite system failures.

     Transaction follows ACID properties.

# How does transaction work?
        BEGIN_TRANSACTION
            -Debit from Ben's account (A)  - business logic
            -Credit to Paul's account (B)  - business logic
           If All Success
                COMMIT;
           Else
                ROLLBACK;
        END_TRANSACTION

       You need @transaction

       Add the package in pom.xml
            <dependency>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-starter-data-jpa</artifactId>
		  </dependency>

        @Transactional
        public Book addBook(Book book) {
           return bookRepository.save(book);
        }

       On application level, add @EnableTransactionManagement

        @EnableTransactionManagement - will allow to enable transaction management
        Although its not necessary and spring will do it automatically, it is recommended to add it for clarity and explicitness.
        public class SpringBootApplicationDemoApplication {}

      Can be applied at CLASS level or METHOD level.

# METHOD / FUNCTION LEVEL
    Only method /function  will be transactional
       @Transactional
       public Book addBook(Book book) {
          return bookRepository.save(book);
       }

# CLASS LEVEL
    - It will allow all the PUBLIC method and not the PRIVATE methods
       @Transactional
       public class BookService {
          public Book addBook(Book book) {
             return bookRepository.save(book);
          }
       }

# Transaction Management in Spring use AOP   

     Transaction Management in Spring use AOP 
        |
        |
        |------------------>Uses pointcut expression to search for methods annotated with @Transactional
        |                   @within("org.springframework.transaction.annotation.Transactional")
        |
        |
        |
        |------------------>Once point cut expression matches, eua an "Around" type advice (before and after function)
        |                   invokeWithinTransaction method present in TransactionInterceptor class
        |
# Three Job which invokeWithinTransaction with DO
     . Create Transaction
     . Invoke Class/ Method
     . Commit / Rollback Transaction

    Add debug inside the BookService class in add  method
    Add debug inside the BookControler class in add  method

    Use the Postman to test the transaction management

    How it works internally

# Transactional Context
      
# Transaction Managers in spring
        . Core component in Transactions
        . Responsible for managing transactions
            Example
                 1. Create Transaction
                 2. Invoke Class/ Method
                 3. Commit / Rollback Transaction

        This is parent interface for all transaction managers
                            
                              Interface
                        TransactionManager  (Parent Interface)
                                |
                                |  extends
                                |
                                ▼ Interface
                        PlatformTransactionManager.java -----------> getTransaction,Commit ,Rollback  (3 Abstract Methods)
                                |
                                |
                                |
                                ▼ Abstract class
                        AbstractionPlatformTransactionManager.java -----------> Provides Implementation of (getTransaction,Commit ,Rollback)
                                |
                                |
                                |
                                ▼
        ----------------------------------------------------------------------------------------------------
        |                       |    Concrete classes       |                                   |
        |                       |                           |                                   |
        DataSource              Hibernate                   JPA                                 JTA
        TransactionManager      TransactionManager      TransactionManager                      TransactionManager (2 pahase commit transaction)
        |
        |
        |
        ▼
        JDBC
        TransactionManager

        spring will choose on Runtime based on the configuration and requirements

        Test on Consor
        Debug mode ON BookService
        TransactionAspectSupport.currentTransactionStatus

# TWO TYPES OF TRANSACTION MANAGERS
         1) Declarative - job done after declarative transaction management
                . Transaction Management Through Annotation
                . @Transactional
                . Spring boot will choose appropriate transaction manager based on the configuration and requirements
                . We can create explicit transaction manager and tell spring to choose .

            Example
                create the DataSourceTransactionManager
                com/chisumo/SpringBootApplicationDemo/Config/AppConfig.java

        Code:

        Configuration
        public class AppConfig {
        
                //JDBC connection
                @Bean
                DataSource dataSource(){
                DriverManagerDataSource dataSource = new DriverManagerDataSource();
                dataSource.setDriverClassName("org.h2.Driver"); //com.mysql.cj.jdbc.Driver
                dataSource.setUrl("jdbc:h2:mem:testdb");
                dataSource.setUsername("sa");
                dataSource.setPassword("password");
                return dataSource;
            }

            @Bean
            public PlatformTransactionManager transactionManager(DataSource dataSource){
                return new DataSourceTransactionManager(dataSource);
            }
        
            @Bean
            public TransactionTemplate transactionTemplate(PlatformTransactionManager transactionManager){
                return new TransactionTemplate(transactionManager);
            }
        }
    
        How to use inside BookService

                @Transactional(transactionManager = "transactionManager")

                public Book addBook(Book book) {
                   return bookRepository.save(book);
                }

         2) Programamatic
                . Handle Transaction programmatically through code .Dont use the code but write the code
                . Flexible but diffucult to mantain
                . Which case to use this > Very specific case 

                example:

                @Component
                public class User{
                    @Transactional
                    public void updateUser(User user){
                        //1.Update DB
                        //2.external API Call (thrird party)
                        //3.Update DB
                    }
                }
        There two Approaches for Programmatic (Handle by ourself instead of spring)

            1 
                    
                @Component
                public class FirstProgrammaticApproach {
                
                    PlatformTransactionManager transactionManager;
                
                        public FirstProgrammaticApproach(PlatformTransactionManager transactionManager) {
                            this.transactionManager = transactionManager;
                }
            
                public void updateUser() {
                    TransactionStatus status = transactionManager.getTransaction(null);
            
                    try {
                        System.out.println("D Operation");
                        transactionManager.commit(status);
                    } catch (Exception e) {
                        transactionManager.rollback(status);
                    }
            
                }
            }
        use inside the BooksController
             private final FirstProgrammaticApproach firstProgrammaticApproach;

            PostMapping("/createBook")
            public ResponseEntity<Book> addBook(@RequestBody Book book) {
                Book createBook = bookService.addBook(book);
                firstProgrammaticApproach.updateUser();
                return ResponseEntity.ok(createBook);
            }

        2: Second approach you dont need to call getTransaction, commit or rollback ,Use the transactionTemplate
                This approach will handle for us
                create SecondProgrammaticApproach
                SpringBootApplicationDemo/src/main/java/com/chisumo/SpringBootApplicationDemo/Service/SecondProgrammaticApproach.java

            Code:
                @Component
                public class SecondProgrammaticApproach {
                TransactionTemplate transactionTemplate;
                
                    public SecondProgrammaticApproach(TransactionTemplate transactionTemplate) {
                        this.transactionTemplate = transactionTemplate;
                    }
                
                    public void updateUser(){
                        TransactionCallback<TransactionStatus> dbOperationTask = (TransactionStatus status)->{
                            System.out.println("Performing database operation");
                            return status;
                        };
                        transactionTemplate.execute(dbOperationTask);
                    }
                }




# Spring Transaction Propagation  (propagated to another method)   
        1) REQUIRED
        2) SUPPORTS
        3) MANDATORY
        4) REQUIRES_NEW
        5) NOT_SUPPORTED
        6) NEVER
        7) NESTED

     Transaction Propagation refers to how transactions behave when a method annotated with @Transactional is called 
     within another method that may or may not have an active transaction .

        Example
            On the same application.
            @Transactional
            Method 1------------------------> Method 2
        Will be handled inside the propagation , dependent on the use case ,Task will done.

##   1) REQUIRED : By default, if you dont specify the propagation type , it will be REQUIRED.

     eg BookService class
  
         @Transactional
         public Book addBook(Book book) {
           return bookRepository.save(book);
        }

        or 
        @Transactional(propagation = Propagation.REQUIRED)
            public Book addBook(Book book) {
               return bookRepository.save(book);
            }

        It means it require a Transaction . SO whose is call is calling this method will be responsible for creating a transaction.
        Is BookController class .Controller doesnt need to create a transaction.

      
         @PostMapping("/createBook")
            public ResponseEntity<Book> addBook(@RequestBody Book book) {
                Book createBook = bookService.addBook(book);
        
                secondProgrammaticApproach.updateUser();
                firstProgrammaticApproach.updateUser();
        
                return ResponseEntity.ok(createBook);
            }

        Test: Use the application in DEBUG MODE
              Try to ponst on /createBook on service and controller
               Via Postman create a new book
                On IntelliJ go to evaluate expression
                    TransactionAspectSupport.currentTransactionStatus()

        Mark: @Transactional(propagation = Propagation.REQUIRED)

## 2 ) REQUIRES_NEW
        Mark: @Transactional(propagation = Propagation.REQUIRES_NEW)
        Is used to isolate another transaction. eg logging , auditing , 
        To perform independent operation eg Sending notifications, which isolated from existing transaction.
        Retry new mechanism 
        Will suspend the existing transaction from calling method,it will start new transaction.


            Example
                @Transactional
                @PostMapping("/createBook")
                public ResponseEntity<Book> addBook(@RequestBody Book book) {
                    Book createBook = bookService.addBook(book);
            
                    secondProgrammaticApproach.updateUser();
                    firstProgrammaticApproach.updateUser();
            
                    return ResponseEntity.ok(createBook);
                }

            @Transactional(propagation = Propagation.REQUIRES_NEW)
            public Book addBook(Book book) {
               return bookRepository.save(book);
            }


        Test: Use the application in DEBUG MODE
              Try to ponst on /createBook on service and controller
               Via Postman create a new book
                On IntelliJ go to evaluate expression
                    TransactionAspectSupport.currentTransactionStatus()

       It will start new transaction

## 3) MANDATORY
        They should be existing transaction in the calling Method. 
        it will throw exception if the calling method doesnt have Transaction.
        No new transaction will be enfrced 
        
        Example
                BookService
                 @Transactional(propagation = Propagation.MANDATORY)
                public Book addBook(Book book) {
                   return bookRepository.save(book);
                }

                BookController class
                @Transactional
                @PostMapping("/createBook")
                public ResponseEntity<Book> addBook(@RequestBody Book book) {
                    Book createBook = bookService.addBook(book);
            
                    secondProgrammaticApproach.updateUser();
                    firstProgrammaticApproach.updateUser();
            
                    return ResponseEntity.ok(createBook);
                }

            Test: Use the application in DEBUG MODE
              Try to ponst on /createBook on service and controller
               Via Postman create a new book
                On IntelliJ go to evaluate expression
                    TransactionAspectSupport.currentTransactionStatus()

         IF YOU DONT PROVIDE ,WILL THROW EXCEPTION.SHOULD BE EXISTING TRANSACTION

## 4) NESTED
        it will run in the nested way .
        If the calling method doesnt have transaction this will start new transaction .It will behave like 
        REQUIRED
        it will create a SAVE POINT
        it USED for partial rollback.


            example
                BookService
                 @Transactional(propagation = Propagation.NESTED)
                public Book addBook(Book book) {
                   return bookRepository.save(book);
                }

                BookController class
                @Transactional
                @PostMapping("/createBook")
                public ResponseEntity<Book> addBook(@RequestBody Book book) {
                    Book createBook = bookService.addBook(book);
            
                    secondProgrammaticApproach.updateUser();
                    firstProgrammaticApproach.updateUser();
            
                    return ResponseEntity.ok(createBook);
                }

## 4) SUPPORTS
        will support the Transaction if the calling method have a transaction .
         If we dont have the Transaction in calling method , we will not have.

            Example
                BookService
                 @Transactional(propagation = Propagation.SUPPORTS)
                public Book addBook(Book book) {
                   return bookRepository.save(book);
                }

                BookController class
                @Transactional
                @PostMapping("/createBook")
                public ResponseEntity<Book> addBook(@RequestBody Book book) {
                    Book createBook = bookService.addBook(book);
            
                    secondProgrammaticApproach.updateUser();
                    firstProgrammaticApproach.updateUser();
            
                    return ResponseEntity.ok(createBook);
                }

            Test: Use the application in DEBUG MODE
              Try to ponst on /createBook on service and controller
               Via Postman create a new book
                On IntelliJ go to evaluate expression
                    TransactionAspectSupport.currentTransactionStatus()


## 4) NOT_SUPPORTED
        if the calling method has the Transaction , the Service class will suspended.
        Then the transaction will be resumed again . eg for third party 
            
            @Transactional(propagation = Propagation.NOT_SUPPORTED)
                public Book addBook(Book book) {
                   return bookRepository.save(book);
                }

            @Transactional
            @PostMapping("/createBook")
            public ResponseEntity<Book> addBook(@RequestBody Book book) {
                Book createBook = bookService.addBook(book);
        
                secondProgrammaticApproach.updateUser();
                firstProgrammaticApproach.updateUser();
        
                return ResponseEntity.ok(createBook);
            }

        If you dont provide , it not return null

## 4) NEVER
        This particular transaction will never be started. It will be suspended if the calling method has the Transaction annotation.
                Example:
                    @Transactional(propagation = Propagation.NOT_SUPPORTED)
                    public Book addBook(Book book) {
                       return bookRepository.save(book);
                    }

        It will throw an exception if the calling method has the Transaction annotation.

            @Transactional
            @PostMapping("/createBook")
            public ResponseEntity<Book> addBook(@RequestBody Book book) {
                Book createBook = bookService.addBook(book);
        
                secondProgrammaticApproach.updateUser();
                firstProgrammaticApproach.updateUser();
        
                return ResponseEntity.ok(createBook);
            }

            Test: Use the application in DEBUG MODE
              Try to ponst on /createBook on service and controller
               Via Postman create a new book
                On IntelliJ go to evaluate expression
                    TransactionAspectSupport.currentTransactionStatus()


        BUT if you remove the @Transactional annotation from the controller, the transaction will not throw an exception.
       eg Monitoring you application , system heath check

# TRANSACTION ISOLATION LEVEL

    What is isoloation ?
        You have multiple application running in parrell, ISOLATE
                 Transaction A                                    Transaction B
        T1        |  update Book set bookName                       |
                  |  "HarryPotter" Where bookId = 1                 |
            ----- |-------------------------------------------------|--------
                  |                                                 |Select *from Book where bookId = 1
        T2        |                                                 |
                  |                                                 |
          --------|-------------------------------------------- ----|-----------
                  |                                                 |
        T3        |                                                 |
                  |                                                 |
        
        How these application will impact you data ? by using isolation level
        it's Global concept and not for Spring 

      WHY ISOLATION LEVEL ? They're solving some problems while running parrallel Transactions.
      Like: Dirty Reads , non-Repeatable Read , Phantom Read can occur (Problems)

        1: Dirty Reads :Two transcation will started for two API
                  ransaction A                                    Transaction B (dirty Reads)
        T1        |  update Book set bookName                       |
                  |  "HarryPotter" Where bookId = 1                 |
            ----- |-------------------------------------------------|--------
                  |                                                 |Select *from Book where bookId = 1
        T2        |                                                 |
                  |                                                 |
          --------|-------------------------------------------- ----|-----------
                  |                                                 |
        T3        |                                                 |
                  |                                                 |

         2: Non-Repeatable Read  (return on row)
              Two queries executed by Transaction A and Transaction B are shown below:
              If the same query is executed by both transactions, the results may differ.

                   Transaction A                                    Transaction B 
        T1        |  Select * from Book Where bookId = 1;           |
                  |                                                 |
            ----- |-------------------------------------------------|--------
                  |                                                 |Update Book Set bookName = "HarryPorte" Where bookId = 1
        T2        |                                                 |
                  |                                                 |
          --------|-------------------------------------------- ----|-----------
                  |Select * from Book Where bookId = 1;             |
        T3        |                                                 |
                  |                                                 |
         
         3: Phantom Reads
              Different data in chunk of book
                EXAMPLE
                bookId          bookName          price
                1                Harry Porter      50
                2                Jon Doe           39
                3                Rose John         40
                ---------------------------------------

            

                   Transaction A                                    Transaction B 
        T1        |  Select * from Book Where price < 100;          |
                  |        chunk of book                            |
            ----- |-------------------------------------------------|--------
                  |                                                 |insert into Book values(5, "HarryPorte", 50);
        T2        |                                                 |
                  |                                                 |
          --------|-------------------------------------------- ----|-----------
                  |Select * from Book Where price < 100;            |
        T3        |                                                 |
                  |                                                 |


        1) DEFAULT
            
        Example:
            @Transactional(isolation = Isolation.DEFAULT)
            public Book addBook(Book book) {
                return bookRepository.save(book);
            }

            @Transactional(propagation = Propagation.REQUIRES_NEW ,isolation = Isolation.DEFAULT)
            public Book addBook(Book book) {
               return bookRepository.save(book);
            }
            MySQL will have its own isolation level . postgress
           DEFAULT CAN ME ALL FOUR  (READ_UNCOMMITTED, READ_COMMITTED, REPEATABLE_READ, SERIALIZABLE)
            
        2) READ_UNCOMMITTED
                Used when you want to read uncommitted data
                 Dirt reads , non-repeatable read and phantom can occur
                 will not have locks

        TRANSACTION WILL HAVE LOCKS

        2) READ_COMMITTED
                 Dirty read can be prevented ; but non-repeatable read and phantom read can occur by using LOCKS
                  Used in multiple application
                
          EXAMPLE
                bookId          bookName          price
                1                Harry Porter     50
                ---------------------------------------
            
         TYPES OF LOCKS
              Shared Locks(reading) - lock particular rows partially .Locks can be shared btn transactions
                       Leave Immediately after reading

                  Transaction A                                     Transaction B (dirty Reads)
        T1        |  update Book set bookName                       |
                  |  "HarryPotter" Where bookId = 1                 |
            ----- |-------------------------------------------------|--------
                  |                                                 |Select *from Book where bookId = 1
        T2        |                                                 |
                  |                                                 |
          --------|-------------------------------------------- ----|-----------
                  |                                                 |
        T3        |                                                 |
                  |                                                 |

              Exclusive Locks (updating) - lock entire table
                  But when it exclusive Lock while Update ,NO Read will happen

                    
                  Transaction A                                     Transaction B (dirty Reads)
        T1        |  update Book set bookName                       |
                  |  "HarryPotter" Where bookId = 1                 |
            ----- |-------------------------------------------------|--------
                  |                                                 |Select *from Book where bookId = 1
        T2        |                                                 |
                  |                                                 |
          --------|-------------------------------------------- ----|-----------
                  |                                                 |
        T3        |                                                 |
                  |                                                 |


        3) REPEATABLE_READ
              Dirty Reads and Non-Repeatable Reads are prevented but Phantom Reads are still possible
              It acqure Shared Locks for entire table/Transaction.Released at the end of transaction
               It will return the same data
              It will update the data once the sahred locks is finished.
              No repeatable reads will be prevented.
              Phatom reads will ocurr.

                    EXAMPLE
                bookId          bookName          price
                1                Harry Porter     50
                ---------------------------------------

                    
                   Transaction A                                    Transaction B 
        T1        |  Select * from Book Where price < 100;          |
                  |        chunk of book                            |
            ----- |-------------------------------------------------|--------
                  |                                                 |insert into Book values(5, "HarryPorte", 50);
        T2        |                                                 |
                  |                                                 |
          --------|-------------------------------------------- ----|-----------
                  |Select * from Book Where price < 100;            |
        T3        |                                                 |
                  |                                                 |

        4) SERIALIZABLE
                This will solve all the problems.
                Dirty Reads, Non-Repeatable Reads and Phantom Reads will be prevented.
                Apply Lock On Range which satisfy the condition./clause
                shared and exclusive lock
                shared lock on read and exclusive lock on write
                Less concurrency

                  Transaction A                                      Transaction B 
        T1        |  Select * from Book Where price < 100;          |
                  |        chunk of book                            |
            ----- |-------------------------------------------------|--------
                  |                                                 |insert into Book values(5, "HarryPorte", 50);
        T2        |                                                 |
                  |                                                 |
          --------|-------------------------------------------- ----|-----------
                  |Select * from Book Where price < 100;            |
        T3        |                                                 |
                  |                                                 |


# TRANSACTION TIMEOUTS

# READ ONLY TRANSACTIONS
       

        
                                
















            


