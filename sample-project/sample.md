 Project
 https://www.youtube.com/watch?v=L053gKHbxnk

# Sample Project

## Dependencies

    - mysql-connector-java: 8.0.33
     - commons-dbcp2: 2.14.0

# Create Domain Package
     - create Book class
     - create getter and setter methods for Book class

# Create Respository Package
     - create BookRespository class
     - Establish Connection to Database by creating the class ConnectionFactory
     - BookRepository need the connection from ConnectionFactory
     - BookRepository dependent on connectionFactory , we call dependency injection
     - add some methods to BookRepository

#  LAYER OF APPLICATION 
      1: they form layer of persistence into application (Deal with data persistence)
            sample-project/src/main/java/com/chisumo/java/domain/Book.java
            sample-project/src/main/java/com/chisumo/java/repository/BookRepository.java

      How can we develop the service layer of application
         
          1 . create a service package com.chisumo.java.service
          2 . create a class called BookService

        what is the service ? 
        - Service is a layer of application that deals with business logic
            . purchaseBook(...)
                . update stock(...)
                . add sales entry(...)
                . mailService.sendNotification(...)
            Form single service operation

      API Layer
        create the api package
            sample-project/src/main/java/com/chisumo/java/api
        Create a class called BookAPI
        Create a Model called GetBookResponse

      MVC
      Create a controller package
       create a class called BookController


