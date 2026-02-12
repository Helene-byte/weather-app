package org.example.service;

import org.example.model.Location;
import org.example.repository.LocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class LocationService {
    @Autowired
    private LocationRepository locationRepository;

    @Autowired
    private OpenWeatherService openWeatherService;

    public List<Location> getLocationsForUser(int userId) {
        List<Location> locations = locationRepository.findByUserId(userId);
        for (Location loc : locations) {
            var weather = openWeatherService.getWeatherSync(loc.getLatitude().doubleValue(), loc.getLongitude().doubleValue());
            loc.setTemp(weather.getTemp());
            loc.setFeelsLike(weather.getFeelsLike());
            loc.setHumidity(weather.getHumidity());
            loc.setDescription(weather.getDescription());
            loc.setIcon(weather.getIcon());
        }
        return locations;
    }

    public void addLocationForUser(int userId, String name, double lat, double lon, String country, String state) {
        locationRepository.save(new Location(name, userId, lat, lon, country, state));
    }

    public void deleteLocation(int locationId) {
        locationRepository.deleteById(locationId);
    }
}
