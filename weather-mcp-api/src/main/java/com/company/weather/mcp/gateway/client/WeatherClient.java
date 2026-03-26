package com.company.weather.mcp.gateway.client;

import com.company.weather.mcp.gateway.common.response.WeatherResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class WeatherClient {

    private final WebClient webClient;

    public WeatherClient(WebClient webClient) {
        this.webClient = webClient;
    }

    public Mono<WeatherResponse> getWeather(double latitude, double longitude) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/v1/forecast")
                        .queryParam("latitude", latitude)
                        .queryParam("longitude", longitude)
                        .queryParam("current", "temperature_2m,relative_humidity_2m")
                        .queryParam("timezone", "America/Sao_Paulo")
                        .build())
                .retrieve()
                .bodyToMono(WeatherResponse.class);
    }
}