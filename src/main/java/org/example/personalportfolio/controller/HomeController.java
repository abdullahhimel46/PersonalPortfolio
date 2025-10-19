package org.example.personalportfolio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping({"/","","/home"})
    public String home(Model model) {
        model.addAttribute("title","Home");
        return "master";
    }

    @GetMapping("/projects")
    public String projects(Model model) {
        model.addAttribute("title","Project");
        return  "master";
    }

    @GetMapping("/resume")
    public String resume(Model model) {
        model.addAttribute("title","Resume");
        return  "master";
    }

    @GetMapping("/contact")
    public String contact(Model model) {
        model.addAttribute("title","Contact");
        return  "master";
    }
}
