package com.oceanview.reservation.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelpController {

    @GetMapping("/help")
    public String help() {
        return "help";
    }

    @GetMapping("/exit")
    public String exit() {
        return "exit";
    }
}
