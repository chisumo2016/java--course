# Mastering @ConditionalOnProperty in Spring Boot  - Annotation
          Need ? Why ? Use Cases ? Scenarios ?

        . prequisites
            Dependency Injection
            Bean Lifecycle
            Bean Scope
            Annotation

# Why ConditionalOnProperty ?
                The primary reason for using @ConditionalOnProperty in Spring Boot is to control which components, beans,
                 or configurations are loaded into the application context based on external configuration properties.

               In simple terms, it allows you to tell Spring:
                "Only create this bean if a particular configuration property has a specific value."

               1. Why do we need it?
            Consider an enterprise application with several integrations:
            - Payment gateway
              - CRM integration
              - Email notification service
              - Audit logging
              - Third-party APIs
                Not every environment needs all these integrations 

        Hi Cheatn , Please attach the doc description plus your github link


# What is ConditionalOnProperty ?
        Bean is created conditionally .

#  Use Cases
          Scenarios to Handle :
              1 :- We want to create only one bean .either MySqlConnection or NoSqlConnection
                     Company is migrating 
                            MySql ------------------>NoSql
              2 :- We have 2 components sharing dame db. but 1  need  MySqlConnection and other need  NoSqlConnection

                                  This codebase should create a bean conditionally based on the property value.
                      ----------> Common Codebase <--------------
                     |                                           |
                     |                                           |  pomxl file
            pomxl    | get MySqlConnection                        | get NoSqlConnection     
                     A                                           B
                     NoSqlConnection should be Null              myDBConnection should be Null

           prefix + value = key (find the configuration inside properties file) 
           havingValue    = will the value
           matchIfMissing  = it will inejct the bean if you mark

       Example :
                public class DBConnection {

                @Autowired(required = false)
                MySqlConnection mySqlConnection;
            
                @Autowired(required = false)
                NoSqlConnection noSqlConnection;
            
                @PostConstruct //FUNC will called after the object is created
                public void init(){
                    System.out.println("DBConnection init");
                    System.out.println("MySqlConnection: "+ mySqlConnection);
                    System.out.println("NoSqlConnection: "+ noSqlConnection);
                }
            }

       MySqlConnection file
        @Component
        @ConditionalOnProperty(
        prefix ="sqlconnection" ,
        value= "enabled" ,
        havingValue = "true",
        matchIfMissing = false)
        public class MySqlConnection {
        
            public MySqlConnection(){
                System.out.println("MySqlConnection Init");
            }
        }


        NoSqlConnection file
            @Component
            @ConditionalOnProperty(
            prefix ="nosqlconnection" ,
            value= "enabled" ,
            havingValue = "true",
            matchIfMissing = false)
            
            public class NoSqlConnection {
            
                public NoSqlConnection(){
                    System.out.println("NoSqlConnection Init");
                }
            }

        
# Advantages  ( @ConditionalOnProperty )
       . Toggling features eg MySqlConnection or NoSqlConnection
       . Avoid cluttering application context with unnecessary beans (avoid few beans at runtime, not needed)
       . Save Memory , Time as Beans are not loaded at runtime
       . Reduce Application startup time
            

# Disadvantages ( @ConditionalOnProperty )
       . Misconfiguration can happen
          application.properties
                nosqlconnection.enabled=create
                sqlconnection.enabled=false
       . Code Complexity increases when over used 
       . Complexity in managing conditional beans
      









