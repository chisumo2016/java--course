#  Spring Boot Caching with Redis : Setup, Operations & Examples Explained
     Agenda
        .What is Redis
        .Connect Spring Boot App To Redis

# What is Redis (distributed)
    Is an open-source, in-memory data structure store used as a database, cache, and message broker.

        https://redis.io/docs/latest/operate/oss_and_stack/
         A Node1     A Node2   A Node3  each will have its own cache
            |        |            |
              =====================
                       Cache (Redis) - widely used
                        |
                      Database
    Can store in RAM (Random Access Memory) - faster

# DOCKER
    https://redis.io/docs/latest/operate/oss_and_stack/install/archive/install-stack/docker/
        docker run -d --name redis-cache -p 6379:6379 redis

# INSTALL REDIS CLI
    https://redis.io/docs/latest/clients/
        brew install redis
        redis-cli

# TELL SPRING BOOT TO USE REDIS IN PROPERTIES FILES
       # CACHING- REDIS
    spring.cache.type=redis
    spring.data.redis.host=localhost
    spring.data.redis.port=6379
    spring.cache.cache-names=weather
    spring.data.redis.timeout=60000

    ERROR : cacheManager
    A component required a bean named 'cacheManager' that could not be found.

    ROSULUTION
    Add the dependency to pom.xml
      <dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-data-redis</artifactId>
		</dependency>

    Run Application
    CLI tYPE
        redis-cli get weather 
        (nil)
        redis-cli get weather::Mumbai
        redis-cli keys "*"


    Run Application via debugger 
    Debugging in IntelliJ IDEA
        cache.get("Pune)
        cache.getName("Pune)





















