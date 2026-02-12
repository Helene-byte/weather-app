package org.example.repository;

import org.example.model.Location;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
@Repository
public class LocationRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Location> findByUserId(int userId) {
        String sql = "SELECT * FROM locations WHERE user_id = ?";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Location loc = new Location();
            loc.setId(rs.getInt("id"));
            loc.setName(rs.getString("name"));
            loc.setUserId(rs
                    .getInt("user_id"));
            loc.setLatitude(BigDecimal.valueOf((rs.getDouble("latitude"))));
            loc.setLongitude(BigDecimal.valueOf((rs.getDouble("longitude"))));
            return loc;
        }, userId);
    }
}
