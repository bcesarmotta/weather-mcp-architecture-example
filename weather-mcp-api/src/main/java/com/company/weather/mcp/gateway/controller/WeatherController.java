package com.company.weather.mcp.gateway.controller;

import com.company.weather.mcp.gateway.common.response.WeatherResponse;
import com.company.weather.mcp.gateway.service.WeatherService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    private final WeatherService service;

    public WeatherController(WeatherService service) {
        this.service = service;
    }

    @GetMapping("/current")
    public Mono<WeatherResponse> getWeather(
            @RequestParam double lat,
            @RequestParam double lon
    ) {
        return service.getCurrentWeather(lat, lon);
    }
}