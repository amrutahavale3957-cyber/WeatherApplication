package com.weather.app;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {

    private final String API_KEY = "721d8e701b1bb1947acdc57a4a577841";

    private final String BASE_URL =
            "https://api.openweathermap.org/data/2.5/weather?q={city}&appid={key}&units=metric";

    public Object getWeather(String city) {
        RestTemplate restTemplate = new RestTemplate();
        String url = BASE_URL
                .replace("{city}", city)
                .replace("{key}", API_KEY);

        return restTemplate.getForObject(url, String.class);
    }
}
