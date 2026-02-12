package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Location {
    private int id;
    private String name;
    private int userId;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private Double temp;
    private Double feelsLike;
    private Integer humidity;
    private String description;
    private String icon;
    private String country;
    private String state;

    public Location(String name, int userId, double lat, double lon, String country, String state) {
        this.name = name;
        this.userId = userId;
        this.latitude = BigDecimal.valueOf(lat);
        this.longitude = BigDecimal.valueOf(lon);
        this.country = country;
        this.state = state;
    }
}
