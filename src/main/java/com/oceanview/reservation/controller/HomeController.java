package com.oceanview.reservation.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import static com.oceanview.reservation.web.AuthInterceptor.SESSION_USER;

@Controller
public class HomeController {

    @GetMapping({"/", "/home"})
    public String home(Model model, HttpSession session) {
        model.addAttribute("username", session.getAttribute(SESSION_USER));
        return "home";
    }
}
