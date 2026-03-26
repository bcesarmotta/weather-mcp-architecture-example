package com.company.weather.mcp.gateway.service;

import com.company.weather.mcp.gateway.client.WeatherClient;
import com.company.weather.mcp.gateway.common.response.WeatherResponse;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class WeatherService {

    private final WeatherClient client;

    public WeatherService(WeatherClient client) {
        this.client = client;
    }

    public Mono<WeatherResponse> getCurrentWeather(double lat, double lon) {
        return client.getWeather(lat, lon);
    }
}