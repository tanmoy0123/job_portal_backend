package com.career_portal_microservice_backend.controller.dashboard;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;


@Controller
public class HomeController {

    @GetMapping("/")
    public String homePage(Principal principal, Model model) {
        model.addAttribute("username", principal.getName());
        return "dashboard/index"; // resources/templates/index.html
    }

}
