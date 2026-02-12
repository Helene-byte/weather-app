package org.example.controller;

import org.example.model.Session;
import org.example.model.User;
import org.example.repository.SessionRepository;
import org.example.repository.UserRepository;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.time.LocalDateTime;
import java.util.UUID;

@Controller
public class AuthController {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SessionRepository sessionRepository;

    @GetMapping("/sign-in")
    public String signInPage(@RequestParam(value = "error", required = false) String error,
                             @RequestParam(value = "username", required = false) String username,
                             Model model) {
        if (error != null) model.addAttribute("error", error);
        if (username != null) model.addAttribute("username", username);
        return "sign-in";
    }

    @PostMapping("/sign-in")
    public String signIn(@RequestParam String username,
                         @RequestParam String password,
                         HttpServletResponse response,
                         Model model) {
        User user = userRepository.findByLogin(username);
        if (user == null || !BCrypt.checkpw(password,
                user.getPassword())) {
            model.addAttribute("error", "Invalid username or password.");
            model.addAttribute("username", username);
            return "sign-in";
        }
        UUID sessionId = UUID.randomUUID();
        LocalDateTime expiresAt = LocalDateTime.now().plusHours(12);
        // TODO remove
        System.out.println("Saving session: " + sessionId);
        sessionRepository.save(new Session(sessionId, user.getId(), expiresAt));
        Cookie cookie = new Cookie("SESSION_ID", sessionId.toString());
        cookie.setPath("/weatherapp");
        cookie.setHttpOnly(true);
        cookie.setMaxAge(12 * 3600);
        response.addCookie(cookie);
        return "redirect:/";
    }

    @GetMapping("/sign-up")
    public String signUpPage(@RequestParam(value = "error", required = false) String error,
                             @RequestParam(value = "username", required = false) String username,
                             Model model) {
        if (error != null) model.addAttribute("error", error);
        if (username != null) model.addAttribute("username", username);
        return "sign-up";
    }

    @PostMapping("/sign-up")
    public String signUp(@RequestParam String username,
                         @RequestParam String password,
                         @RequestParam("repeat-password") String repeatPassword,
                         Model model) {
        if (!password.equals(repeatPassword)) {
            model.addAttribute("error", "Passwords don't match.");
            model.addAttribute("username", username);
            return "sign-up";
        }
        if (password.length() < 4) {
            model.addAttribute("error", "Password must be at least 4 characters long.");
            model.addAttribute("username", username);
            return "sign-up";
        }
        if (userRepository.existsByLogin(username)) {
            model.addAttribute("error", "Account with this email already exists.");
            model.addAttribute("username", username);
            return "sign-up";
        }
        String hashed = BCrypt.hashpw(password, BCrypt.gensalt());
        userRepository.save(new User(username, hashed));
        return "redirect:/sign-in";
    }

    @PostMapping("/logout")
    public String logout(HttpServletRequest request, HttpServletResponse response) {
        // Удаляем cookie SESSION_ID
        Cookie cookie = new Cookie("SESSION_ID", "");
        cookie.setPath("/weatherapp");
        cookie.setMaxAge(0);
        response.addCookie(cookie);

        // (Опционально) Можно
//        удалить сессию из БД, если нужно
        // Например:
         Cookie[] cookies = request.getCookies();
         if (cookies != null) {
             for (Cookie c : cookies) {
                 if ("SESSION_ID".equals(c.getName())) {
                     sessionRepository.deleteById(UUID.fromString(c.getValue()));
                 }
             }
         }

        return "redirect:/sign-in";
    }
}
