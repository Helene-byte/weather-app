package org.example.controller;

import org.example.model.Location;
import org.example.model.User;
import org.example.service.LocationService;
import org.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@Controller
public class HomeController {
    @Autowired
    private LocationService locationService;

    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String home(HttpServletRequest request, Model model) {
        // Получаем текущего пользователя (например, из сессии)
        User user = userService.getCurrentUser(request);
        model.addAttribute("user", user);

        if (user != null) {
            List<Location> locations = locationService.getLocationsForUser(user.getId());
            model.addAttribute("locations", locations);
        }
        return "index";
    }
}
