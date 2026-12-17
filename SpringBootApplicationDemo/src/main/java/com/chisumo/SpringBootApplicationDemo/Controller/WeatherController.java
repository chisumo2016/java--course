package com.chisumo.SpringBootApplicationDemo.Controller;

import com.chisumo.SpringBootApplicationDemo.Entity.Weather;
import com.chisumo.SpringBootApplicationDemo.Repository.WeatherRepository;
import com.chisumo.SpringBootApplicationDemo.Service.CacheInspectionService;
import com.chisumo.SpringBootApplicationDemo.Service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CachePut;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/weather")
public class WeatherController {

    private  final WeatherService weatherService;


    private final WeatherRepository weatherRepository;

    @Autowired
    CacheInspectionService cacheInspectionService;

    public WeatherController(
            WeatherService weatherService,
            WeatherRepository weatherRepository) {

        this.weatherService = weatherService;
        this.weatherRepository = weatherRepository;
    }


    @GetMapping
    public String getWeather(@RequestParam String city) {
        String weatherByCity = weatherService.getWeatherByCity(city);
        return weatherByCity;
    }

    @PostMapping
    public Weather addWeather(@RequestBody Weather weather) {
        return weatherRepository.save(weather);
    }

    @GetMapping("/all")
    public List<Weather> getAllWeather() {
        return weatherRepository.findAll();
    }

    @PutMapping("/{city}")
    public String updateWeather(@PathVariable String city, @RequestParam String weatherUpdate) {
        return weatherService.updateWeather(city, weatherUpdate);
    }

    @DeleteMapping("/{city}")
    public String deleteWeather(@PathVariable String city) {
        weatherService.deleteWeather(city);
        return "Weather data for " + city + " has been deleted and cache evicted.";
    }

    @GetMapping("/health")
    public String getHealth() {
        return "Healthy";
    }

    @GetMapping("/cacheData")
    public void getCacheContents() {
        cacheInspectionService.printCacheContents("weather Cache");
    }


}
