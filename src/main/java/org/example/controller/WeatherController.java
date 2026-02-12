package org.example.controller;

import org.example.dto.LocationDto;
import org.example.dto.WeatherDto;
import org.example.model.User;
import org.example.service.OpenWeatherService;
import org.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@Controller
public class WeatherController {
    @Autowired
    private OpenWeatherService openWeatherService;

    @Autowired
    private UserService userService;

    @GetMapping("/search")
    public String search(@RequestParam String city, Model model, HttpServletRequest request) throws Exception {
        List<LocationDto> locations = openWeatherService.searchLocations(city, 5);
        model.addAttribute("locations", locations);
        model.addAttribute("searchQuery", city); // <-- добавь это!
        // Для отображения логина пользователя:
        User user = userService.getCurrentUser(request);
        model.addAttribute("user", user);
        return "search-results";
    }

    @GetMapping("/weather")
    public String weather(@RequestParam double lat, @RequestParam double lon, Model model) throws Exception {
        WeatherDto weather = openWeatherService.getWeather(lat, lon);
        model.addAttribute("weather", weather);
        return "weather";
    }
}
