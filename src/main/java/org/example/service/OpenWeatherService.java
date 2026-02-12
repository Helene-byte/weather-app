package org.example.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.dto.LocationDto;
import org.example.dto.WeatherDto;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Arrays;
import java.util.List;
@Service
public class OpenWeatherService {
    private static final String API_KEY = "e6c41478cb2f6449d654cf61c65b2533";
    private static final String GEO_URL = "http://api.openweathermap.org/geo/1.0/direct";
    private static final String WEATHER_URL = "https://api.openweathermap.org/data/2.5/weather";
    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public List<LocationDto> searchLocations(String city, int limit) throws IOException, InterruptedException {
        String url = String.format("%s?q=%s&limit=%d&appid=%s", GEO_URL, city, limit, API_KEY);
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).GET().build();
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        return Arrays.asList(objectMapper.readValue(response.body(), LocationDto[].class));
    }

    public WeatherDto getWeather(double lat, double lon) throws IOException, InterruptedException {
        String url = String.format("%s?lat=%f&lon=%f&units=metric&appid=%s", WEATHER_URL, lat, lon, API_KEY);
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).GET().build();
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        JsonNode node = objectMapper.readTree(response.body());

        WeatherDto dto = new WeatherDto();
        dto.setTemp(node.get("main").get("temp").asDouble());
        dto.setFeelsLike(node.get("main").get("feels_like").asDouble());
        dto.setHumidity(node.get("main").get("humidity").asInt());
        dto.setDescription(node.get("weather").get(0).get("description").asText());
        dto.setIcon(node.get("weather").get(0).get("icon").asText());
        dto.setCity(node.get("name").asText());
        dto.setCountry(node.get("sys").get("country").asText());
        return dto;
    }

    public WeatherDto getWeatherSync(double lat, double lon) {
        try {
            return getWeather(lat, lon); // getWeather как в предыдущем примере
        } catch (Exception e) {
            // обработка ошибки, можно вернуть null или дефолтный объект
            return new WeatherDto();
        }
    }
}
