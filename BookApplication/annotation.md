# SPRING BOOT ANNOTATION
     REST API
            @Controller
              @RestController
              @RequestMapping
              @GetMapping
              @PostMapping
              @PutMapping
              @DeleteMapping
              @PathVariable
              @RequestParam
              @RequestBody
              @ResponseBody
              @Component
              @Service
              @Repository
              @Autowired
       
      @Controller
        Is the class which handles HTTP requests and returns responses.(Write API)
        Which comes outside the application will land to this controller.

      Example
           User ---> Application
                        Server
                        Tomcat   /getEmp---->DispatcherServlet -/getEmp-->uses HandlerMapping
                        jboss
                        jetty

      @RestController (not rendering the UI rather than JSON)
             Is the combination of  @Controller and @ResponseBody
        
            RestController = @Controller + @ResponseBody combination of these 2

      @RequestMapping : map the incoming HTTP requests onto specific handler methods.
              @RequestMapping(path = "/employer", method = RequestMethod.GET)
      @GetMapping
           Its an interface which is used to map HTTP GET requests onto specific handler methods.
           @RequestMapping(path = "/addEmployee", method = RequestMethod.POST)
            public String addEmployee(Employee employee) {
                return "Employee added";
            }

      @RequestMapping(path = "/employer", method = RequestMethod.GET) TO 

      @GetMapping("/employer")

      @PostMapping
            @RequestMapping(path = "/addEmployee", method = RequestMethod.POST)
             @PostMapping("/addEmployee")

      @PutMapping
        @RequestMapping(path = "/updateEmployee", method = RequestMethod.PUT)
        PutMapping("/updateEmployee")

      @DeleteMapping
        @RequestMapping(path = "/deleteEmployee", method = RequestMethod.DELETE)
        @DeleteMapping(path = "/deleteEmployee")

      @PathVariable
         localhost:8080/employerByIdByPathId/1

          @GetMapping(path = "/employerByIdByPathId/{empId}")
            public String getEmployerByPathID(@PathVariable Integer empId) {
                return "Employer id";
            }

          or
           @GetMapping(path = "/employerByIdByPathId/{id}")
            public String getEmployerByPathID(@PathVariable( name = "id") Integer empId) {
                return "Employer id";
            }

      @RequestParam 
        we 're going to accept the request from user pass to use 
        Fetch single value from the URL eg by id 
             @GetMapping(path = "/employerById")
                public String getEmployerId(@RequestParam Integer empId) {
                    return "Employer id";
                }

      @RequestBody - will accept the json body from the client, convert to object
          localhost:8080/addEmployee   POST
            {
               "name": "John Doe",
               "empId": "J1233",
               "department": "IT",
            }

           @PostMapping("/addEmployee")
                public String addEmployee(@RequestBody Employee employee) {
                    return "Employee added";
                }

      @ResponseBody  - Will return the json body

      @Component  - As ou mark a class as component, spring will create an instance of the class and manage it
      
     @Service  - Convert to object  , is the specialization of component 
               will the business logic  from backend
        Create package called Service 
        Create a class called EmployeeService 
            EmployeeService employeeService = new EmployeeService();

        @Service  
        public class EmployeeService {
        
            public String getEmployee() {
                return "Employee";
            }
        }
      @Repository
          Another component of specilization only
          Talk to DB
          This class will do some db operation 
          Create a package called Repository 
          Create a class  called EmployeeRepository
          This class will do some db operation 
            @Repository
            public class EmployeeRepository {
            
                public String getEmployeeName(){
                    //db operation - get employee from db
                    return "John";
                }
            }


      @Autowired
         To inject the dependency injection  inside the class
         You want to bring the service into controller
             @Autowired
             EmployeeService employeeService;

         Spring will inject the dependency injection for us
        We can be ready to call the backend service
         But Service will not hva any idea .We will connect to databas /repos

     
            public class EmployeeService {

                    @Autowired
                     EmployeeRepository employeeRepository;
                
                    public String getEmployee() {
                        return "Employee";
                    }
                }

         We call in 3 different ways
            Field Autowiring/Injection
            Setter Injection
            Constructor Injection
        
