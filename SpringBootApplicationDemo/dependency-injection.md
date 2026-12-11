# SPRING DEPENDENCY INJECTION
      - Pre-requities
      - Why Dependency Injection
      - Dependency Injection and Its Types
          - Field Injection
          - Setter Injection
          - Constructor Injection
      - Problems faced during DI
           - Circular Dependency
           - Unsatified Dependency
# Pre-requities
    Understanding the Lifecycle of Spring Beans

# Why Dependency Injection
    
    To avoid tight coupling  when creating objects on spring boot.
    1: Tight Coupling
       User And Order Classes are tightly coupled . In future it maight create problems
     2: Concreate Impement to avaoid that .
          Order order = new OnlineOrder(); //concreate implementation to avoid tight coupling

     It break the SOLID principles which is DEPENDENCY INVERSION PRINCIPLE D in SOLID
     Dependency inversion Rule of S.O.L.I.D principal.
       . Do not depend on concrete implementation , rather depend on abstraction
             Order order = new OnlineOrder(); Just create an object of order instead of concrete implementation

          Example:
                  public class User { //user is dependent on order
                    //Order order = new Order(); //u cant instantiate an interface / tight coupling
                
                    //Order order = new OnlineOrder(); //concreate implementation to avoid tight coupling
                
                    Order order;
                
                    public User(Order order) {
                        this.order = order;
                        System.out.println("Initializing User");
                    }
                }
         Will be taken by IOC container
       . Dependency inversion can be achieved by Dependency Injection
          . We can make classes independent of dependencies .
          . No More tight coupling

       Inject dependencies at Runtime .  when you run the application

# Dependency Injection and Its Types
     It occurs when the application in running at runtime.

# 3 TYPES OF DEPENDENCY INJECTION
     1: Field Injection
          . Dependency is set into fields of class
                    public class User {
                      @Autowired
                      Order order;

                      public User(Order order) {
                        this.order = order;
                      }
                    }
          . Spring uses reflection, it iterates over fields and resolves dependencies

          Advantages of Field Injection
             . Simple and easy to use 

          Disadvantages if Field Injection
             . Cannt be used with Immutable fields eg Final will throw an error
                    @Autowired
                    public final Order order;
    
             . Chances of NPE (no point of exception)
                    

      2: Setter Injection
            . Dependency is set using setter of field .
            . We have to annotate the method using @Autowired.
                    @Component
                    public class User { //user is dependent on order
                    
                        Order order;
                    
                        @Autowired
                        public void setOrder(Order order) {
                            this.order = order;
                        }
                    
                        public User() {
                    
                            System.out.println("Initializing User");
                        }
                    
                    }
            INSTEAD OF INJECTING THE AT FIELD LEVEL, we user the SETTER 

             Advantages of Setter Injection
             . Dependency can be changes anytime after object creation
                eg in OnlineOrder class
                        public static void main(String[] args) {
                            User user = new User();
                            Order order = new Order();
                            user.setOrder(order);
                        }
             . Easy for Junit testing , we can pass mock objects in dependency easily ,

             Disadvantages if Field Injection
                 . Field cannot be marked as final
                       eg final Order order;
                 . Difficult ro read and mantain , as per standard s




      3: Constructor Injection (Used in IT industry)
          . Dependency will be resolved at time of INITIALIZATION of object .
          . It's recommended to use constructor injection as it's more secure and reliable .
                    @Autowired
                    public User(Order order) {
                
                        System.out.println("Initializing User");
                    }

          WHEN 1 constructor is present, @Autowired is not mandatory .
                public User(Order order) {
                
                        System.out.println("Initializing User");
                    }
          
          Advantages of Constructor Injection
             . All mandatory dependencies will be injected at time of initialization itself .
             . Makes 100% sure that our object will be initialized with all the required dependencies .
             . Avoids NullPointer Exception (NPE) .
             . We can create immutable objects . using constructor injection .
                   eg  final Order order;
             . Fail Fast - Fail at compilation only in case of missing dependencies .

                     @Component
                    public class User {
                    Order order;
                    OnlineOrder onlineOrder;
                
                
                    @Autowired
                    public User(Order order, OnlineOrder onlineOrder) {
                
                        this.onlineOrder = onlineOrder;
                        this.order = order;
                        System.out.println("Initializing User");
                    }

# Problem faced during DI
     1) Circular Dependency
        eg
          Autowiring Order inside User and User inside Order
        Order ---------(Adding Order inside)----------->User
        |                                               |
        Order <---------(Adding Order Order)-----------User
        
        Order is depend on User
        User is depend on  Order

       To resolve that we can use Lazy Annotation .
                @Autowired
                @Lazy
                public User(Order order) {
                    this.order = order;
                    System.out.println("Initializing User");
                }

        The second way to use PostConstruct
                @PostConstruct
                public  void init() {
                    order.setOrder(this);
                }


     2) Unsatisfied Dependency
           1. @Primary
           2. @Qualifier

           @Autowired
            public User(@Qualifier("onlineOrder") Order order ) {
                this.order = order;
        
                System.out.println("Initializing User");
            }

      IF you have one interface and u have multiple implementation of that interface then you can use @Qualifier to specify which implementation to use.

















           
          