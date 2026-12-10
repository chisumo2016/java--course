  # SPRING DATA JPA 
     1 . Introduction and what is Spring Data JPA
     2 . JPA Architecture and Entity Lifecyle
     3 . Spring Data JPA Implementation
     4 . Spring Data  JPA Relationships

## 1 . Introduction and what is Spring Data JPA

       Old where of connecting 
        JDBC (Java Database Connection)
        
       STEPS
          1:Load the JDBC Driver
          2:Establish a Connection
          3:Create a SQL Query
          4:Prepare the Statement
          5:Set Parameters
          6:Execute the Query

       SPRING JDBC CAME TO PICTURE
            STEPS CONNECT TO DB (AUTOMATICALLY FOR ME)
            https://spring.io/projects/spring-data-relational
          1:Load the JDBC Driver
          2:Establish a Connection
          3:Create a SQL Query
          4:Prepare the Statement
          5:Set Parameters
          6:Execute the Query

# ORM (OBJECT RELATION MAPPING)
            Frameworks
                 Hibernard
                 EclipseLink
                 OpenJPA

       Java Object  -------->  id | name
                               ___ |______   -> DATABABE
                               ___ |______

# JAVA PERSISTENCE API (JPA) / SET OF GUIDELINE OR INTEFACES
    This isnt  Frameworks, is the specification provided by Java in order to manage the relational java datbase inside spring application.
    It needs the IMPLEMENTATION .
          Example : HIBERNATE AND JDBC


                 JAVA PERSISTENCE API (JPA)
                           Hibernate
                           JDBC

     Why do need the JPA instead of Hibernate or JDBC

# SPRING BOOT APP
                SPRING BOOT App
                       |
                       |
                       |
                     ----- 
                     Spring Data JPA - abstraction which use JPA
                     Java Persistance API - Need an implementation like  eg Hibernate, JDBC
                        Hibernate
                        JDBC  - database connection 
                    ------
                      |
                      |
                    Database 

     Spring Data JPA - CRUD

## 2 . JPA Architecture and Entity Lifecyle 
         . Archectecture of JPA
         . Entity Lifecycle
         . Understand Internals of JPA

                        ORM 
            Java Object  ---MAP TO TABLE ----->     id | name
                                                   ___ |______   -> DATABABE
                                                   ___ |______

        Java Object is called entity

                                                Persitance    - define in JPA
            Persistance Context(CACHE, store entity)         |   Creates 
                                                            |
                                                Entity Manager Factory - Its used to create Entity Manager one per application
    Database<------                                         |
                                        interact            |   Creates
             Enity Transaction <------ (cretes)            Entity Manager (interface inside java, responsible for manages entity) , will not interact with DB
             Query (hIBERNATE)            <------            |
                                                            |
                                                            | Manages
                                                          Entity (java object)eg product


# ENTITY LIFE CYCLE
                                    Removed------------------flush()----DB
                    removed()        |   | persist()
     Transient ---->.persist()       Managed ----------------flush()---->DB
                                     |   |  <---------------find()------DB
                       detach()      |   |
                       close()       |   |
                       clear()       |   | merge()
                                     |   |
                                    Detached

     Transient  -> Persistent : By calling persist() or save()
     Parsistent -> Detached :   By calling detach() or when the EntityManager closes
     Parsistent -> Removed :    By calling remove() 
     Detach     -> Parsistent : By calling merge() 

## 3 . Spring Data JPA Implementation
       . Setup Application Management Project eg https://start.spring.io/
             dependenisi
                spring web
                Spring Data JPA
                H2 Database 
            Click Generate 

        name of project Application-Management-System

         Application-Management-System/src/main/java/com/example/management
           - controllers
           - Entity  eg Applicant
           - repositories
           - service

       . Create Entities
       . Spring Data JPA Annotations
       . Repositories
            1. CrudRepository
            2. JpaRepository
            3. PaginationAndSortingRepository
       .Inbuilt methods for CRUD
       .Query Methods
       .@Query Annotations


       

    
           
         

    
























                             
    
        