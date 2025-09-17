package com.career_portal_microservice_backend.controller.containerController;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@Slf4j
public class ContainerController {

    @GetMapping("/container")
    public String containerController() {

        return "container/index";
    }


    @GetMapping("/admin/dashboard")
    public String adminDashboard() {
        log.info("Admin Dashboard");
        return "Here is your admin dashboard";
    }
}