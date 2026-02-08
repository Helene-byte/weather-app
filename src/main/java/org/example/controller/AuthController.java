package org.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

@Controller
public class AuthController {
    @GetMapping("/sign-in")
    public String signInPage(@RequestParam(value = "error", required = false) String error, Model model) {
        if (error != null) {
            model.addAttribute("error", "Invalid username or password.");
        }
        return "sign-in";
    }

    @PostMapping("/sign-in")
    public String signIn(@RequestParam String username,
                         @RequestParam String password,
                         Model model) {
        // TODO: Add your authentication logic here
        boolean loginSuccess = false/* check credentials in DB */;
        if (!loginSuccess) {
            model.addAttribute("error", "Invalid username or password.");
            return "sign-in";
        }
        // TODO: Set session/cookie
        return "redirect:/"; // or your main page
    }

    @GetMapping("/sign-up")
    public String signUpPage(@RequestParam(value = "error", required = false) String error, Model model) {
        if (error != null) {
            model.addAttribute("error", error);
        }
        return "sign-up";
    }

    @PostMapping("/sign-up")
    public String signUp(@RequestParam String username,
                         @RequestParam String password,
                         @RequestParam("repeat-password") String repeatPassword,
                         Model model) {
        // Simple validation example
        if (!password.equals(repeatPassword)) {
            model.addAttribute("error", "Passwords don't match.");
            return "sign-up";
        }
        if (password.length() < 4) {
            model.addAttribute("error", "Password must be at least 4 characters long.");
            return "sign-up";
        }
        // TODO: Check if user exists, save user to DB, etc.
        boolean userExists = true/* check user in DB */;
        if (userExists) {
            model.addAttribute("error", "Account with this email already exists.");
            return "sign-up";
        }
        // TODO: Save user to DB
        return "redirect:/sign-in";
    }
}
