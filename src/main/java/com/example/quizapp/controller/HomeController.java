package com.example.quizapp.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String defaultAfterLogin(Authentication authentication) {
        if (authentication == null) {
            return "redirect:/login";
        }
        
        for (GrantedAuthority auth : authentication.getAuthorities()) {
            if (auth.getAuthority().equals("ROLE_ADMIN")) {
                return "redirect:/admin/dashboard";
            } else if (auth.getAuthority().equals("ROLE_USER")) {
                return "redirect:/user/dashboard";
            }
        }
        return "redirect:/login";
    }
}

