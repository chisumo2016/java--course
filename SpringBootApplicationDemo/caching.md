# SPRING BOOT CACHING
    Huge amount of data.

     Agenda
        . What is cache ?
        . Cache in Spring Boot
        . Types of caching
            - In Memory
            - Distributed
        . Annotations Used In Caching
             - @EnableCaching
             - @Cacheable
             - @CachePut
             - @CacheEvict
             - @Caching

# What is cache  ?
    example
        People Queing (receptionist)------------>Library ------------->Shelf of Books (find the book and return to particular person)
            Application                 Book(cache)                    Database

                                 ----------->Application
                                                |
                                                | (Introduce Cache)- layer btn application and database
                                                |
                                                |
                                                Database
    why  use Caching
        . Reduce latency : Faster access to data compared to fetching from database or an external service
        . Decrease load : Reduce the number of calls to the backend systems or databases .
        . Improve scalability : Helps applications handle higher traffic loads efficiently .

# Cache in Spring Boot
    1. Enable Caching
        . @EnableCaching via configuration file or Application itself 
        Run the applicatin in debug mode to see the cache in action
         Controller->service->repository->cache->database

        @@Cacheable(value = "weather", key = "#city")
         If u make two request will not go back to service ,it will land to client
         Controller->service->repository->cache->database
        It picks from cache

    VIEW CACHE INSPECTION
        create CacheInspectionService.java inside Service package

    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-cache</artifactId>
    </dependency>

# Types of caching
    1: Cache is created in memory inside the application (ConcurrentHashMap) -> HEAP AREA

        A Node1     A Node2   A Node3  each will have its own cache
            |        |            |
            DB       DB          DB  
        
        If you update no1, it will update in cache and database but not in other nodes (Problem in MEMORY)
        read data inconsistency

    2: Distributed Caching (Redis, Hazelcast, etc.) -> HEAP AREA

        A Node1     A Node2   A Node3  each will have its own cache
            |        |            |
              =====================
                       Cache (Redis) - widely used
                        |
                      Database

        If you update no1, it will update in cache and database and in other nodes (Problem solved)
        read data consistency

                @EnableCaching
                public class AppConfig {
                    @Bean
                    public CacheManager cacheManager() {
                        return new ConcurrentMapCacheManager("weather");
                    }
                }

        @Cacheable(value = "weather", key = "#city")
        WeatherService class
            @Cacheable(value = "weather", key = "#city")
            public String getWeatherByCity(String city) {
                System.out.println("Fetching data from DB for city: " + city);
                Optional<Weather> weather = weatherRepository.findByCity(city);
                return weather.map(Weather::getForecast).orElse("Weather data not available");
            }

# Annotations Used In Caching
    @CachePut - Update data in cache and database as well.Weather as well
        @Cacheable(value = "weather", key = "#city")

    @CacheEvict: 

            @DeleteMapping("/{city}")
            public String deleteWeather(@PathVariable String city) {
                weatherService.deleteWeather(city);
                return "Weather data for " + city + " has been deleted and cache evicted.";
            }
    @CacheEvict(value = "weather", key = "#city")

        @Transactional
        @CacheEvict(value = "weather",key = "#city")
        public void deleteWeather(String city) {
            System.out.println("Removing weather data for city: " + city);
            weatherRepository.deleteByCity(city);
        }

        Delete weather data for a city and evict the cache and database

    NOTE ALL THE CACHE WAS IN MEMORY -TO AVOID THIS WE USE REDIS
