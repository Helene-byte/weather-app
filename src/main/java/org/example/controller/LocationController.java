package org.example.controller;

import org.example.model.User;
import org.example.service.LocationService;
import org.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpServletRequest;

@Controller
public class LocationController {
    @Autowired
    private LocationService locationService;
    @Autowired
    private UserService userService;

    @PostMapping("/location/add")
    public String addLocation(
            @RequestParam String name,
            @RequestParam double lat,
            @RequestParam double lon,
            @RequestParam String country,
            @RequestParam(required = false) String state,
            HttpServletRequest request
    ) {
        // Получаем текущего пользователя
        User user = userService.getCurrentUser(request);
        if (user == null) {
            return "redirect:/sign-in";
        }
        locationService.addLocationForUser(user.getId(), name, lat, lon, country, state);
        return "redirect:/";
    }

    @PostMapping("/location/delete")
    public String deleteLocation(@RequestParam("locationId") int locationId, HttpServletRequest request) {
        // (опционально) можно проверить, что пользователь владеет этой локацией
        locationService.deleteLocation(locationId);
        return "redirect:/";
    }
}
