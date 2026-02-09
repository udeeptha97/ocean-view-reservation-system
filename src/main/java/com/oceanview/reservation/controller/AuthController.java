package com.oceanview.reservation.controller;

import com.oceanview.reservation.dto.LoginForm;
import com.oceanview.reservation.service.AuthService;
import com.oceanview.reservation.web.AuthInterceptor;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/login")
    public String loginPage(Model model,
                            @RequestParam(value = "error", required = false) String error,
                            @RequestParam(value = "logout", required = false) String logout) {
        model.addAttribute("loginForm", new LoginForm());
        model.addAttribute("error", error != null);
        model.addAttribute("logout", logout != null);
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(@Valid @ModelAttribute LoginForm loginForm,
                          BindingResult bindingResult,
                          HttpSession session,
                          Model model) {

        if (bindingResult.hasErrors()) {
            return "login";
        }

        boolean ok = authService.authenticate(loginForm.getUsername().trim(), loginForm.getPassword());
        if (!ok) {
            model.addAttribute("error", true);
            return "login";
        }

        session.setAttribute(AuthInterceptor.SESSION_USER, loginForm.getUsername().trim());
        return "redirect:/home";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login?logout=1";
    }
}
