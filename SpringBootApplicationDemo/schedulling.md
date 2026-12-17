# Scheduling Explained: Fixed Rate, Fixed Delay & Crons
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

      