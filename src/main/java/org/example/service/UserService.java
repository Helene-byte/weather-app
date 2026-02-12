package org.example.service;

import org.example.model.Session;
import org.example.model.User;
import org.example.repository.SessionRepository;
import org.example.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import java.util.UUID;

@Service
public class UserService {
    @Autowired
    private SessionRepository sessionRepository;

    @Autowired
    private UserRepository userRepository;

    public User getCurrentUser(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();
        if (cookies == null) return null;
        for (Cookie cookie : cookies) {
            if ("SESSION_ID".equals(cookie.getName())) {
                try {
                    UUID sessionId = UUID.fromString(cookie.getValue());
                    // TODO remove
                    System.out.println("SESSION_ID from cookie: " + sessionId);

                    Session session = sessionRepository.findById(sessionId);
                    // TODO remove
                    System.out.println("Session from DB: " + session);
                    if (session != null) {
                        return userRepository.findById(session.getUserId());
                    }
                } catch (Exception ignored) {}
            }
        }
        return null;
    }
}
