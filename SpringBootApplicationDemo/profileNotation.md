# Configuration Spring Boot Application
      .Application Properties
      .Profile Specific configuration (test , production)

# Profiling and @Profile in Spring 
      . What is Profiling ?
      . How to use  ?
      . @Profile Annotation

# What is Profiling ?
        Application
                            username = devUserName---------> will done in Application.properties
                            password = devPassword
           Dev/Local Machine ---------------------------> Database

          Deploy to another machine 

                            username = qaUserName
                            password = qaPassword
           QA/Stage Machine ---------------------------> Database


                                username = prodUserName
                                password = prodPassword
           Production/Live  ---------------------------> Database


        This username and password is just example
        There are so many other configuratin , which are different in different environments
            . URL
            . port
            . Connection Timeout values
            . Retry count etc

# How to do it ?
      . Add configuration in 'application.properties'
      . But how to handle different config for different environments ?

# How to handle different config for different environments ?
      . Add configuration in 'application.properties'
      . But how to handle different config for different environments 
      . Tha when Profilin comes into picture

                                            application.properties (parent)
                                                    |
                                                    |
                                                    |
        --------------------------------------------------------------------------------------------
        | (child)                                   |                                               |
        application-{profile1}.properties           application-{profile2}.properties               application-{profileN}.properties 
        application-dev.properties                   application-qa.properties                      application-prod.properties 
        
        You can create multiple properties files for different environments and specify the active profile using the 'spring.profiles.active' property in the 'application.properties' file.
         
         NOTE : If  one properties is missing spring will use the parent properties file. Even the password is missing .
               If the parent file missing will collapse .

# How to Set Profile 
      . At Application startup we can tell spring to pick specfic application.properties file .
      . Using spring.profiles.active configuration in 'application.properties' file.
           eg spring.profiles.active=dev 

# How to configure profile config dynamically
      . 2 Ways
      . 1 while application startup using command
           A) mvn spring-boot:run -Dspring-boot.run.profiles=prod 
                via edif conf
           B) Add profile in pom.xml file.
                <profiles>
                    <profile>
                        <id>local</id>
                        <properties>
                            <spring.profiles.active>dev</spring.profiles.active>
                        </properties>
                    </profile>
                </profiles>
      . Add run using mvn spring-boot:run -Pproduction

# @Profile Annotation
      . Using Profile annotation we can tell spring boot, to createa bean only when particular profile is activee/set .
      . To inject the Beans or Not to inject the Beans based on the profile.
            spring.profiles.active=qa
            spring.profiles.active=qa,prod the prod will be picked.