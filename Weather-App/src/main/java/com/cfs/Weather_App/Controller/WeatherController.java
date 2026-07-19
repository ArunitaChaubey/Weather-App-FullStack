package com.cfs.Weather_App.Controller;

import com.cfs.Weather_App.Service.WeatherService;
import com.cfs.Weather_App.dto.WeatherForeCast;
import com.cfs.Weather_App.dto.WeatherResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/weather")
@CrossOrigin
public class WeatherController {

    @Autowired
    private WeatherService service;

    @GetMapping("/{city}")
    public String getWeatherData(@PathVariable String city){
        return service.test();
    }

    @GetMapping("/my/{city}")
    public WeatherResponse getWeather(@PathVariable String city){
        return service.getData(city);
    }

    @GetMapping("/forecast/{city}")
    public WeatherResponse getForecast(@PathVariable String city){
        return service.getData(city);
    }

    @GetMapping("/forecast")
    public WeatherForeCast getForecast(@RequestParam String city, @RequestParam int days){
        return service.getWeatherForeCast(city, days);
    }
}
