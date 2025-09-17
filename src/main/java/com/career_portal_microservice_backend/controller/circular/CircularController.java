package com.career_portal_microservice_backend.controller.circular;

import com.career_portal_microservice_backend.model.circular.Circular;
import com.career_portal_microservice_backend.model.circular.Position;
import com.career_portal_microservice_backend.service.circular.CircularService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/circulars")
public class CircularController {

    private final CircularService circularService;

    public CircularController(CircularService circularService) {
        this.circularService = circularService;
    }

    @GetMapping()
    public String getAllCirculars(Model model) {

        List<Circular> all = circularService.getAll();

        Circular circular = new Circular();
        circular.setPositions(List.of(new Position()));


        model.addAttribute("circular", circular);
        model.addAttribute("circulars", all);
        model.addAttribute("postLookups", circularService.postLookups());
        model.addAttribute("categoryLookup", circularService.experienceCategoryLookups());

        return "circular/list";
    }

    @PostMapping("/save")
    public String saveCircular(@ModelAttribute("circular") Circular circular,
                               @RequestParam("refDoc") MultipartFile refDoc,
                               @RequestParam("circularPdf") MultipartFile circularPdf,
                               Model model) {
        try {
            circularService.saveCircular(circular, refDoc, circularPdf);
        } catch (Exception e) {
            model.addAttribute("error", "Failed to upload files: " + e.getMessage());
        }
        return "redirect:/circulars";
    }

    @PostMapping("/update/{id}")
    public String updateCircular(@PathVariable("id") Long id,
                                 @ModelAttribute("circular") Circular circular,
                                 @RequestParam(value = "refDoc", required = false) MultipartFile refDoc,
                                 @RequestParam(value = "circularPdf", required = false) MultipartFile circularPdf,
                                 RedirectAttributes redirectAttributes) {
        try {
            circularService.updateCircular(id, circular, refDoc, circularPdf);
            redirectAttributes.addFlashAttribute("success", "Circular updated successfully.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Update failed: " + e.getMessage());
        }
        return "redirect:/circulars";
    }

    @PostMapping("/delete")
    public String deleteCircular(@RequestParam("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            circularService.deleteCircular(id);
            redirectAttributes.addFlashAttribute("success", "Circular deleted successfully.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to delete circular.");
        }
        return "redirect:/circulars"; // Change this to your circular list page route
    }


    // === JSON API for React ===
    @GetMapping("/getCirculars")
    @ResponseBody
    public List<Circular> getCircularsJson() {
        return circularService.getAll();
    }

    @PostMapping("/apply")
    public ResponseEntity<String> applyToCircular(@RequestParam String circularNumber,
                                                  @RequestParam Integer careerId) {
        String message = circularService.applyToCircular(circularNumber, careerId);

        if (message.equals("Applied successfully")) {
            return ResponseEntity.ok(message);
        } else if (message.equals("Already applied")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(message);
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(message);
        }
    }

}