package org.example.repository;

import org.example.model.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public class SessionRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;
    private static final RowMapper<Session> SESSION_ROW_MAPPER  = (rs, rowNum) -> {
     Session session = new Session();
     session.setId(UUID.fromString(rs.getString("id")));
     session.setUserId(rs.getInt("user_id"));
     session.setExpiresAt(rs.getTimestamp("expires_at").toLocalDateTime());
     return session;
    };

    public void save(Session session){
        String sql = "INSERT INTO sessions (id, user_id, expires_at) VALUES (?::uuid,?,?)";
        jdbcTemplate.update(sql, session.getId().toString(), session.getUserId(), session.getExpiresAt());
    }

    public Session findById(UUID id){
        String sql = "SELECT * FROM sessions WHERE id = ?";
        try {
            return jdbcTemplate.queryForObject(sql, SESSION_ROW_MAPPER, id);
        } catch (Exception e){
            return null;
        }
    }

    public void deleteById(UUID id) {
        String sql = "DELETE FROM sessions WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}
