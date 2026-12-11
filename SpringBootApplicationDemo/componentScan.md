# COMPONENT SCAN ANNOTATION
    Scan will be scanned all files /packages
    @ComponentScan 
    . What is component scanning ?
    . Use of @ComponentScan Annotation
    . ComponentScan arguments
        Two Types
          . basePackage
          . exclusions
   
    Example of ecommerce 

    NOTED
        @ComponentScan Should be used along with @Configuration annotation

# What is component scanning ?

    When the application has been initialized will look for BEANS
    Where the spring application will find Beans ? Define by ComponentScan Annotation

# Use of @ComponentScan Annotation
    It present inside @SpringBootApplication annotation ,its part of spring boot application
    You dont to define it manually 

         Eg Diagram
            com.chisumo
            |
            |------------>ecom
            |            |
            |            |----->sub packages
            |            |
            |            |
            |            |------------->EcomApplication.java
            |            |              @ComponentScan        
            |            |
            |
            |

    This beans never initialized ? why ? Because the SpringBootApplicationDemoApplication is in SpringBootApplicationDemoApplication package and it is not included in the component scan. To include it, you can add the package name to the basePackages argument of the @ComponentScan annotation.
     And chisumoassistance out of component scan
               @Service
            public class EcomUtilityService {
            
                public EcomUtilityService() {
                    System.out.println("ecom Utility Service");
                }
            }  
    What can we do to scan other packages ?

             Eg Diagram
            com.chisumo
            |
            |------------>ecom
            |            |
            |            |----->sub packages
            |            |
            |            |
            |            |------------->EcomApplication.java
            |            |              @ComponentScan        
            |            |
            |
            |-------->chisumoassistance
            |            |
            |            |------------->Service
            |            |               |          
            |            |               | ------EcomUtilityService.java    
            |            |             
            In order to scan other package the ComponentScan arguments comes into picture .

# ComponentScan arguments
      Two Types
          . basePackage
                 @SpringBootApplication
                    @ComponentScan(basePackages = "com.chisumo.SpringBootApplicationDemo.chisumoassistance")
                    public class SpringBootApplicationDemoApplication {
                    
                        public static void main(String[] args) {
                            ConfigurableApplicationContext applicationContext = SpringApplication.run(SpringBootApplicationDemoApplication.class, args);
                    
                            System.out.println("content created");
                        }
                    
                    }
     Will scan for only for this package , the rest will not scanned .
         1) 
              @ComponentScan(
                basePackages = {
                        "com.chisumo.SpringBootApplicationDemo.chisumoassistance" ,
                         "com.chisumo.SpringBootApplicationDemo"
                })

         2)
            @ComponentScan(
		        basePackages = "com.chisumo.SpringBootApplicationDemo")

         Add in Class 

            @Configuration
            @ComponentScan(
            basePackages = "com.chisumo.SpringBootApplicationDemo")
            
            public class EcomConfig {
            }


          . exclusions / excludeFilters - exclude the classed or packages inside sprintboot application and the BEAN will not created .

                    @Configuration
                    @ComponentScan(
                    basePackages = "com.chisumo.SpringBootApplicationDemo",
                    excludeFilters = @ComponentScan.Filter(TYEP , CLASSES)
                    )

         @ComponentScan(
            basePackages = "com.chisumo.SpringBootApplicationDemo.chisumoassistance",
            excludeFilters = @ComponentScan.Filter(
                    type = FilterType.ASSIGNABLE_TYPE,
                    classes = {DeprecatedUtilityService.class}
                    )
            )


