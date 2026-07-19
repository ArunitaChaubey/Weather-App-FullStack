package com.cfs.Weather_App.Service;

import com.cfs.Weather_App.dto.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class WeatherService {

    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.api.url}")
    private String apiUrl;

    @Value("${weather.api.forecast.url}")
    private String apiForecastUrl;

    private final RestTemplate template = new RestTemplate();

    public String test() {
        return "Good";
    }

    // Current Weather
    public WeatherResponse getData(String city) {

        String url = apiUrl + "?key=" + apiKey + "&q=" + city;

        Root response = template.getForObject(url, Root.class);

        WeatherResponse weatherResponse = new WeatherResponse();

        weatherResponse.setCity(response.getLocation().getName());
        weatherResponse.setRegion(response.getLocation().getRegion());
        weatherResponse.setCountry(response.getLocation().getCountry());
        weatherResponse.setTemperature(response.getCurrent().getTemp_c());
        weatherResponse.setCondition(response.getCurrent().getCondition().getText());

        return weatherResponse;
    }

    // Forecast
    public WeatherForeCast getWeatherForeCast(String city, int days) {

        String url = apiForecastUrl +
                "?key=" + apiKey +
                "&q=" + city +
                "&days=" + days;

        Root apiResponse = template.getForObject(url, Root.class);

        WeatherForeCast response = new WeatherForeCast();

        // Current weather
        response.setWeatherResponse(getData(city));

        List<DayTemp> dayList = new ArrayList<>();

        for (ForeCastDay forecastDay : apiResponse.getForecast().getForecastday()) {

            DayTemp d = new DayTemp();

            d.setDate(forecastDay.getDate());
            d.setMinTemp(forecastDay.getDay().getMintemp_c());
            d.setAvgTemp(forecastDay.getDay().getAvgtemp_c());
            d.setMaxTemp(forecastDay.getDay().getMaxtemp_c());

            dayList.add(d);
        }

        response.setDayTemp(dayList);

        return response;
    }
}