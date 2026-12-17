package com.chisumo.SpringBootApplicationDemo.Repository;

import com.chisumo.SpringBootApplicationDemo.Entity.Weather;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WeatherRepository  extends JpaRepository<Weather, Long> {
    Optional<Weather> findByCity(String city);
    void deleteByCity(String city);
}
