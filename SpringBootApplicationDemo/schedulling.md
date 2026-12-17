# Scheduling Explained: Fixed Rate, Fixed Delay & Crons
      https://github.com/TekCreek/JavaCourse/tree/main/src/com/tekcreek/javacourse
     https://github.com/codesnippetjava/order-processing-service/blob/main/src/main/java/com/codesnippet/order_processing_service/schedulers/DynamicSchedulerService.java
    OrderProcessing Application
    You can schedule tasks using schedulling .
     
       Agenda .
            . What is Scheduling ? Why ?
            . Enabling Scheduling in Spring Boot
            . Basic Scheduling
                    Types of Scheduling
                    - Fixed Rate
                    - Fixed Delay
                    - Initial Delay
            . Cron Expressions
            . Dynamic Scheduling

# What is Scheduling ? Why 
    Scheduling in Spring Boot allows you to autimate tasks at specific intervals or times .
    SIt helps in running background jobs without manual intervation .

# Why Do We Need Scheduling ?
    Without scheduling, repetitive task must be triggered manually .


# Use Cases of Scheduling
    - Running background jobs
    - Sending emails
    - Sending notifications
    - Updating data
    - Running reports

      Scenario                    |          How Scheduling helps
--------------------------------------------------------------------------------------------------
       Order Processing                     Automatically process pending orders every 5 minutes .            
       Email Notifications                  Send promotional emails daily at midnight
       Data Cleanup                         Delete old data every Sunday at 2PM
       Stock Updates                        Fetch stock prices from API every hour
       System Health Check                  Log System status every minute

#  Enabling Scheduling in Spring Boot
    To add @EnableScheduling annotation to the main application class .
     We enable all configurations related to scheduling in the application.

# Use of @EnableScheduling 
    1: FIXED RATE
            @Service
            public class OderClassScheduler{
        
            @Autowired
            OrderClassRepository orderClassRepository;
        
            @Scheduled(fixedRate = 5000) //5s
            public void processPendingOrders(){
                System.out.println("Processing pending orders.");
        
                List<OrderClass> orders = orderClassRepository.findByStatus("PENDING");
        
                orders.forEach(order -> {
                    order.setStatus("COMPLETED");
                    System.out.println(order.getCustomerEmail());
                    orderClassRepository.save(order);
                });
                System.out.println("Processes {} pending orders." + orders.size());
                }
            }


            | Execute
            |----fixedRate(4s)-->|--------->overlap (Big problem)
            |                    |
            |                    |Execute

    2: FIXED DELAY
        Execute ------fixedDelay------>|Execute--------fixedDelay-------->Execute (No overlap)
        Triggered      (5s)

            @Scheduled(fixedDelay = 5000) //5s
            public void processPendingOrders(){
                System.out.println("Processing pending orders.");
        
                List<OrderClass> orders = orderClassRepository.findByStatus("PENDING");
        
                orders.forEach(order -> {
                    order.setStatus("COMPLETED");
                    System.out.println(order.getCustomerEmail());
                    orderClassRepository.save(order);
                });
                System.out.println("Processes {} pending orders." + orders.size());
            }

    3: Initial Delay

      @Scheduled(initialDelay = 10000, fixedDelay = 5000) //5s
        public void processPendingOrders(){
            System.out.println("Processing pending orders.");
    
            List<OrderClass> orders = orderClassRepository.findByStatus("PENDING");
    
            orders.forEach(order -> {
                order.setStatus("COMPLETED");
                System.out.println(order.getCustomerEmail());
                orderClassRepository.save(order);
            });
            System.out.println("Processes {} pending orders." + orders.size());
        }

# Cron Expressions
         @Scheduled(cron = "* * * * * *")

        *--------second (0 -59)
        *-----------minute (0 -59)
        *--------------hour (0 - 23)
        *------------------day of month (1-31)
        *---------------------------month (1-12)
        *-------------------------------day of week (1-7) (Sunday=0 or 7)

       Run the Job
        https://cronmaker.dev/?utm_source=chatgpt.com

        example
                 @Scheduled(cron = "0 0/5 * * * ?") //5s
                    public void processPendingOrders(){
                        System.out.println("Processing pending orders.");
                
                        List<OrderClass> orders = orderClassRepository.findByStatus("PENDING");
                
                        orders.forEach(order -> {
                            order.setStatus("COMPLETED");
                            System.out.println(order.getCustomerEmail());
                            orderClassRepository.save(order);
                        });
                        System.out.println("Processes {} pending orders." + orders.size());
                    }

#  Dynamic Scheduling
        . What and why Dynamic Scheduling?
        . ThreadPoolTaskScheduler
        . How to implement Dynamic Scheduling?

# What and why Dynamic Scheduling?
     Example (Every 5s order is processed)
                Reschedulled in 1min
            
                         (Chrimas)
                        Application (Ecommerce) - Production

       
       Orders ----------->Process Order Scheduler(processPendingOrders())

       We need dynamic >
                                 (Chrimas)
                        Application (Ecommerce) - Production -----------DataBase

            Orders ----------->Process Order Scheduler(processPendingOrders())
      We will detach and put inside the database 
            When order is increase i wlll incereas the process order .

      VERY IMPORTANT

#  ThreadPoolTaskScheduler
        - Run  multiple  task in parallel

            CREATE the following classes
            ScheduleConfig
            ScheduleConfigRepository
            DynamicSchedulerService
            OrderScheduler
            

        ThreadPoolTaskScheduler - will help us to run multiple tasks in parallel.

# Implementing Dynamic Scheduling
            @Service
            public class DynamicSchedulerService {
        
            @Autowired
            private ScheduleConfigRepository scheduleConfigRepository;
        
            @Autowired
            private OrderScheduler orderScheduler;
        
            private final ThreadPoolTaskScheduler taskScheduler = new ThreadPoolTaskScheduler();
            private ScheduledFuture<?> scheduledTask;
        
            public DynamicSchedulerService() {
                taskScheduler.initialize();
            }
        
            //Save in db
            public void updateCronExpression(String taskName, String newCron) {
                ScheduleConfig config = scheduleConfigRepository.findByTaskName(taskName)
                        .orElse(new ScheduleConfig());
                config.setTaskName(taskName);
                config.setCronExpression(newCron);
                scheduleConfigRepository.save(config);
        
                restartScheduledTask(newCron);
            }
        
            private void restartScheduledTask(String cronExpression) {
                if (scheduledTask != null) {
                    scheduledTask.cancel(false);
                }
        
        
                scheduledTask = taskScheduler.schedule(orderScheduler::processPendingOrders, new CronTrigger(cronExpression));
                }
            }
