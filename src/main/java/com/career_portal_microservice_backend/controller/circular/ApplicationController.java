package com.career_portal_microservice_backend.controller.circular;

import com.career_portal_microservice_backend.model.circular.CircularApplication;
import com.career_portal_microservice_backend.service.circular.CircularService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/applications")
public class ApplicationController {

    private final CircularService circularService;

    public ApplicationController(CircularService circularService) {
        this.circularService = circularService;
    }

    @GetMapping()
    public String getAllApplications(Model model) {

        List<CircularApplication> all = circularService.getAllApplications();
        model.addAttribute("applications", all);

        return "circular/index";
    }

}
