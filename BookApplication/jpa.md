# SPRING DATA JPA
       https://www.youtube.com/watch?v=8J9BskeZrFY&t=19s
       https://www.youtube.com/watch?v=V4Mz8oEhn7k  - Postman
        https://www.youtube.com/watch?v=7nonQ2dYgiE
        https://www.youtube.com/watch?v=X3__pmlEJD0
     1 . Introduction and what is Spring Data JPA
     2 . JPA Architecture and Entity Lifecycle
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
           - Entity  eg Applicant  (@Entity) table inside database
           - repositories
           - service

       . Create Entities
       . Spring Data JPA Annotations
       . Repositories in JPA
            1. CrudRepository : (provide basic CRUD operations), Light weight and simple operations , exte
            2. JpaRepository
            3. paginationand SortingRepository
        .Inbuilt methods for CRUD
       .Query Methods
       .@Query Annotations  :  applicantJpaRepository.findByStatusOrderByNameAsc(name,status);

        http://localhost:8080/h2-console/login.jsp?jsessionid=4627f44ae6329c8b5a498839ef087775


 # CRUDREPOSITORY 
                crudRepository (provide basic CRUD operations), Light weight and simple operations , exte
                     |     
                PagingAndSortingRepository  extend crudRepository (provide basic CRUD operations),
                     |
                JpaRepository  extend to JpaRepository and function of crudRepository , along with jpa function
                                eg flush , save and flush , deletin batch


       Feature                       CrudRepository    PagingAndSortingRepository   JpaRepository
       Basic CRUD operations            Yes                 Yes                         Yes
       Pagination                       No                  Yes                         Yes
       Sorting                          No                  Yes                         yes
       JPA-Specific Methods             No                  No                          Yes
       Custom Query Methods             No                  No                          Yes
       Batch Operations                 No                  No                          Yes

       
# PagingAndSortingRepository
     create repositories/ApplicantPagingAndSortingRepository.java class is inteface

# VALID IN OLDER VERSION OF SPRING DATA
        Repository (marker  interface)
            |
        CrudRepository
            | extends
        PagingAndSortingRepository
            | enxteds
        JpaRepository    

     These above behavihaor is not valid in newer version of spring data
        Iterable<Applicant> all = applicantCrudRepository.findAll(); we want the LIST not  ITERABLE 
        To convert into Iterable and return the List
                 public List<Applicant> getAllApplicants() {
                    Iterable<Applicant> all = applicantCrudRepository.findAll();
                    List<Applicant> applicantList =  new ArrayList<>();//(List<Applicant>) all;
                    all.forEach(applicantList::add);  //use the stream
                    return applicantList;
                  }
       They have introduced 
            ListCrudRepository
            ListPagingAndSortingRepository

# LISTCRUDREPOSITORY
        ListCrudRepository<Applicant, Long> 

# NEW DIAGRAM
        https://github.com/spring-projects/spring-data-commons/
                       Repository(Marker Interface withot methods)
                            |
                            | extends to Repository
                            |
       -------------------------------------------------
       |                                                 |
     CrudRepository                                     PagingAndSortingRepository  (They are not extends to CrudRepository)
       |                                                 |
     ListCrudRepository                                  ListPagingAndSortingRepository
       |                                                 |                                
        --------------------| ---------------------------
                       JpaRepository  


     public interface ApplicantCrudRepository extends ListCrudRepository<Applicant, Long> { // CrudRepository

        }

     application-management-system/src/main/java/com/example/management/service/ApplicantService.java
      public List<Applicant> getAllApplicants() {
        Iterable<Applicant> all = applicantCrudRepository.findAll();
        List<Applicant> applicantList =  new ArrayList<>();//(List<Applicant>) all;
        all.forEach(applicantList::add);  //use the stream
        return applicantList;
    }

    TO
       public List<Applicant> getAllApplicants() {
        return applicantCrudRepository.findAll();
    }

    application-management-system/src/main/java/com/example/management/repositories/ApplicantPagingAndSortingRepository.java
    public interface ApplicantPagingAndSortingRepository extends PagingAndSortingRepository<Applicant, Long> {
        }

     TO
       public List<Applicant> getAllApplicants() {
        return applicantCrudRepository.findAll();
    }
     public interface ApplicantPagingAndSortingRepository extends ListPagingAndSortingRepository<Applicant, Long> {
    }


# TABLE STRUCTURE
        Feature                       CrudRepository    PagingAndSortingRepository   JpaRepository
       Basic CRUD operations            Yes                 No                          Yes
       Pagination                       No                  Yes                         Yes
       Sorting                          No                  Yes                         yes
       JPA-Specific Methods             No                  No                          Yes
       Custom Query Methods             No                  No                          Yes
       Batch Operations                 No                  No                          Yes

## REPOSITORY TYPES
        CrudRepository
        ListCrudRepository
        PagingAndSortingRepository
        ListPagingAndSortingRepository
        JpaRepository

# IMPLEMENT  JPAREPOSITORY

# QUERY NOTATION
        applicantJpaRepository.findByStatusOrderByNameAsc(name,status);

# @Query Annotations  
    Under In JpaRepository interface

    @Query("SELECT a FROM Applicant a WHERE a.name LIKE %:status%")
      List<Applicant> findApplicantsByPartialName( String status); //Query Notation

# SPRING DATA JPA RELATIONSHIPS 
       . Relationship between entities
       . Types of relationships
            . One-to-One (one directional/unique mapping)
            . One-to-Many
            . Many-to-One
            . Many-to-Many

# RELATIONSHIPS BETWEEN ENTITIES 
    - two entities are associated with each other through a relationship.

         Applicant --------->Resume only upload one resume

    Entity Relationship Diagram

## 1 ONE TO ONE RELATIONSHIP
      applicant                     resume
            id long pk                 id    long pk 
          name    string               content     string
          email   string  -1-------1---applicantId long fk
          phone   string
          status  string

      Will store an Id of applicant in Resume table

       Rusume Enity
            @OneToOne
            @JoinColumn(name = "applicantId" , nullable = false)
            private Applicant applicant;//fk

     BY DIRECTIONAL MAPPING
      IN Applicant Entity add private Resume resume;
            @OneToOne(mappedBy = "applicant")
            private Resume resume;

      Error Message after running

        persist the transient instance before flushing

        Its because the id of resume isnt saved 
                public Applicant saveApplicantCrud(Applicant applicant) {

                   return applicantCrudRepository.save(applicant);
                    //return null;
                }

       THIS WHERE THE CASCADING IS COMMING INTO PICTURE
           1: You can save resume , the applicant will be saved automatically
           2: BY USING CASCADING
                @OneToOne(mappedBy = "applicant", cascade = CascadeType.ALL)
                private Resume resume;
            Resume will be added followed by applicant 

      ERROR 
            .PropertyValueException: not-null property references a null or transient value for entity
            Under Resume model

      Problem Here
            .PropertyValueException: not-null property references a null or transient value for entity
            Under Resume model
            @OneToOne
            @JoinColumn(name = "applicantId" , nullable = false)
            private Applicant applicant;//fk

      SOLUTION

         public Applicant saveApplicantCrud(Applicant applicant) {
        
               return applicantCrudRepository.save(applicant);
                //return null;
            }

            TO

            public Applicant saveApplicantCrud(Applicant applicant) {
                /**Resume will be added first because of cascade*/
                Resume resume = new Resume();
                if (resume != null){
                    resume.setApplicant(applicant);
                }
                
               return applicantCrudRepository.save(applicant);
                //return null;
            }

      RUN OK BUT WE'RE GETTING INFINTE LOOP
                    {
	"email": "joes@example.com",
	"id": 1,
	"name": "Jan Joe",
	"phone": "0790883838345",
	"resume": {
		"applicant": {
			"email": "joes@example.com",
			"id": 1,
			"name": "Jan Joe",
			"phone": "0790883838345",
			"resume": {
				"applicant": {
					"email": "joes@example.com",
					"id": 1,
					"name": "Jan Joe",
					"phone": "0790883838345",
					"resume": {
						"applicant": {}
        THIS IS THE PROBLEM WE'RE FACING IT  .BECAUSE OF BY DIRECTIONAL MAPPING IN RUSUME MODEL
        Add the @JsonIgnore annotation to the Applicant field in the Resume class to prevent infinite recursion.
                @OneToOne
                @JoinColumn(name = "applicantId" , nullable = false)
                @JsonIgnore
                private Applicant applicant;//fk

        WORKS OK
    
    WHAT I HAVE LEARNED
        1: CascadeType.ALL
        2: ApplicantService
             public Applicant saveApplicantCrud(Applicant applicant) {
                /**Resume will be added first because of cascade*/
                Resume resume = applicant.getResume();
                if (resume != null){
                            resume.setApplicant(applicant);
                        }
                
                       return applicantCrudRepository.save(applicant);
                        //return null;
                    }
        4: @JsonIgnore  in Resume class
        5: @JsonIgnore  in Applicant class

##  ONE TO MANY

        applications
        id   long pk
        status  string
        position  string    
        applicantId  long fk
           |*(Many)
           |
           |
           |
           |1(one)
         applicants                     resume
          id long pk                   id    long pk 
          name    string               content     string
          email   string  -1-------1---applicantId long fk
          phone   string
          status  string

     Each Application 
      Many appplications associate to one applicant

        STEPS
     - Create  Applications Class
     - Create  Respository Class
     - Create  Service Class
     - Create  Controller Class

    RUN APPLICATIONS
        http://localhost:8080/api/applicants
            {
    "name" :"Jan Joe",
    "email":"joes@example.com",
    "phone" :"0790883838345",
    "status":"Inactive",
	  "resume": {
				"content": "Add content for Jan Joe Resume"
                },
                "applications":[
                {
                "status": "developer",
                "position": "position"
                }
                ]
                }

     ERROR
     .PropertyValueException: not-null property references a null or transient value for entity
       {
            "timestamp": "2026-12-03T22:35:24.706Z",
            "status": 500,
            "error": "Internal Server Error",
            "path": "/api/applicants"
        }

     PROBLEM
        application-management-system/src/main/java/com/example/management/service/ApplicantService.java
       public Applicant saveApplicantCrud(Applicant applicant) {
        /**Resume will be added first because of cascade*/
        Resume resume = applicant.getResume();
        if (resume != null){
            resume.setApplicant(applicant);
        }

       return applicantCrudRepository.save(applicant);
        //return null;
    }

    TO
     public Applicant saveApplicantCrud(Applicant applicant) {
        /**Resume will be added first because of cascade one- one*/
        Resume resume = applicant.getResume();
        
        if (resume != null){
            resume.setApplicant(applicant);
        }

        // One-to-Many: Associate Applications with Applicant
        List<Application> applications = applicant.getApplications();

        //One to many
        if (applications != null){
            for (Application application : applications) {
                application.setApplicant(applicant);
            }
        }
       return applicantCrudRepository.save(applicant);
        //return null;
    }

# 3 MANY TO MANY RELATIONSHIP (LIST)

        Job
         id     long pk
         title  string
         description string
            |* Many
            |
            |* Many 
        applications
        id   long pk
        status  string
        position  string    
        applicantId  long fk
           |*(Many)
           |
           |
           |
           |1(one)
         applicants                     resume
          id long pk                   id    long pk 
          name    string               content     string
          email   string  -One-------One---applicantId long fk
          phone   string
          status  string  

     IT ADVISED TO CREATE A SEPARATE TABLE FOR MANY TO MANY RELATIONSHIP ,STORE JOB ID AND APLLICANT ID 

      The join  table will look something like this 

        applicantId                     jobId
        1                                101
        1                                102
        2                                101
        3                                103
     
     Add an Entity to Applicant 

   
  
    
    `
 
    
         

    
























                             
    
        