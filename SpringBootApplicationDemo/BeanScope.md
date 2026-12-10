# Spring Bean Scopes: Types and Uses Explained
        https://www.youtube.com/watch?v=Pjo50v0yWZ0
    - Pre-requisites:
    - Scope of BEAN :define the lifecycle of a bean in the application context./visibility of the bean
    - 4 Types with Examples
        - Singletone:
        - Prototype:
        - Request:
        - Session:
    CAN BE USED INTO APPLICATON

# BEAN LIFE CYCLE
                          Configuration Loaded
                                |
                                |
    Application Starts------->Ioc Container started------>construct Bean-------->Inject Dependancy into
                                                                                 Constructed Bean
                                                                                     |
                                                                                     |
                                                                                     |
    Bean Destroyed<----------------@PreDestroy <-----------Use The Bean<-------------@PostConstruct

# WHEN BEAN S WILL BE CREATED
                              Bean Creation
                                 |
                                 |
                                 |
      -----------------------------------------------------------
      |                                                         |
      |                                                         |
      |                                                         |
      |                                                         |
      |                                                         |
      Eager Initializatio                                  Lazy Initialization
      -> When we start Application                              -> When Beans are needed
      -> Eg Beans with Singleton Scope                           -> Beans with Prototype /Scope
                                                                 -> @Lazy annotation

# TYPES OF BEAN SCOPE
                  - Singleton
                  - Prototype
                  - Request
                  - Session
                  - Global Session

## Singleton Scope
     Eager initialization
     Default
     Same bean will be returned everywhere  when the application is started / required
      what is the default scope of your Bean ?   singleton 
     Only one single beans will be injected .
     If you dont define the scope of the bean, it will be singleton by default.
     And how do you define the  scope of your bean ? scope annotation comes into picture
        @Scope("singleton")
     The same beans will injected everywhere  when the application is started.

## Prototype Scope
      Each time new object created
      Lazily initialized -new Object os created each time
      Created when needed
        @Scope("prototype")
      ONLY Employee is prototype scope
     Let start our application

## Request Scope
      . One bean per Http request will be created
      . Lazily Initialized 
      . Proxy Mode - When injecting request scoped bean in singletons, a proxy object is created that delegates method calls to the actual request-scoped bean. This allows the request-scoped bean to be injected into singletons without causing issues related to the lifecycle of the request-scoped bean.

## Session Scope 
      . Similar to request scope
      . New Object/Bean for each http session
      . Lazily Initialized 
      . When user access an api , session is created
      . Remains active tilll session is closed/expired

       Session
              ------------------Request 1---------------
              ------------------Request 2---------------
              ------------------Request 3---------------
      BEAN WILL BE CREATED
      When the user click logout, session is destroyed

      But when the  create a request ,new session is created
      Session
              ------------------Request 1---------------
              ------------------Request 2---------------
              ------------------Request 3---------------

      Will start the new session and hashcode .