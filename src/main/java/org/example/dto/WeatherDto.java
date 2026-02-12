package org.example.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WeatherDto {
    private double temp;
    private double feelsLike;
    private int humidity;
    private String description;
    private String icon;
    private String city;
    private String country;
}
