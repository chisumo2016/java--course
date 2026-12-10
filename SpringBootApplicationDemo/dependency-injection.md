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
      3: Constructor Injection (Used in IT industry)
          