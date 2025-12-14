package de.fittrack.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String index() {
        return "index";  // templates/index.html
    }

    @GetMapping("/register")
    public String register() {
        return "register"; // templates/register.html
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard"; // templates/dashboard.html
    }
        @GetMapping("/nutrition")
    public String nutrition() {
        return "nutrition"; // templates/register.html
    }
        @GetMapping("/progress")
    public String progress() {
        return "progress"; // templates/register.html
    }
        @GetMapping("/training")
    public String training() {
        return "training"; // templates/register.html
    }
        @GetMapping("/suggestions")
    public String suggestions() {
        return "suggestions"; // templates/register.html
    }
}
