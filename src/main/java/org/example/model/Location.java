package org.example.model;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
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
}
