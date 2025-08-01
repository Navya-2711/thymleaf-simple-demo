package com.example.thymeleaf.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ThymeleafController {
    
    @GetMapping("/get")
    public String say(Model model) {
        model.addAttribute("data", "Hello Navya, how are you?");
        return "demo"; 
    }
}
