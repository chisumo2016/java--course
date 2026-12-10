# Understanding Layered Architecture in Spring Boot
    Most company the are using 

                         DTO            Utility              Entity             Config 
                          |                |                    |                  |
                        -----------------------------------------------------------------------------
       
        Client--------------->Controller Layer---------------->Service Layer---------------->Repository Layer   
                                                                                                    |
                                                                                                    |
                                                                                                   Database

        Controller Layer : 
                            No Business logic but will forward the request to the Service Layer.
                            Entry point of spring boot application.
                            Write API .
                            Client will call  API
                            Process the request from the user  and retunr the response 

        eg /api/getEmployee.

        Service Layer : Process all the business logic /operations comes from Controller Layer
                        Forward the request to the Repository Layer , I need to get the data from the database

        Repository Layer : 
                            Process all the database operations comes from Service Layer
                            Forward the request to the Database,
                            Process the data from the database
                            Return the data to the Service Layer

        DTO , UTILITY ENTITY AND CONFIGURATION play very important role in the application.
        DTO : Data Transfer Object : java oject will call DTO 
              used for client controller communication
             eg 
                json obj
                /api/addEmployee
                /api/getEmployee

        Entity : java oject will call Entity  eg Book (id , name) 
                 used for database communication
                 direct mapping with table inside databse .

        Utity  :  Common code which has got similarities in controller and service layer. you can put inside utilty
        Config :  Common configuration code you can put to this file and will reflect to entire application.

