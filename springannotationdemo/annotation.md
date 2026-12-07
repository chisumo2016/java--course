# SPRING BOOT ANNOTATION
      @Controller
        Is the class which handles HTTP requests and returns responses.(Write API)
        Which comes outside the application will land to this controller.

      Example
           User ---> Application
                        Server
                        Tomcat   /getEmp---->DispatcherServlet -/getEmp-->uses HandlerMapping
                        jboss
                        jetty

      @RestController
             Is the combination of  @Controller and @ResponseBody
        
            RestController = @Controller + @ResponseBody combination of these 2

      @RequestMapping
              @RequestMapping(path = "/employer", method = RequestMethod.GET)
      @GetMapping
      @PostMapping
      @PutMapping
      @DeleteMapping
      @PathVariable
      @RequestParam
      @RequestBody
      @ResponseBody  - Will return the json body
      @Component
      @Service
      @Repository
      @Autowired