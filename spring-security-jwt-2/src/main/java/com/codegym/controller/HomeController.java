package com.codegym.controller;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private String currentUser() {
        Object principal = SecurityContextHolder.getContext()
                .getAuthentication()
                .getPrincipal();
        return principal instanceof UserDetails
                ? ((UserDetails) principal).getUsername()
                : "Guest";
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("email", currentUser());
        return "home";
    }

    @GetMapping("/admin")
    public String admin(Model model) {
        model.addAttribute("email", currentUser());
        return "admin";
    }
}
