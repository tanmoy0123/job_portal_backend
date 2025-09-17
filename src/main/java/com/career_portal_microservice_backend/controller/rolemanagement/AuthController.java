package com.career_portal_microservice_backend.controller.rolemanagement;

import com.career_portal_microservice_backend.dto.RegisterRequestDTO;
import com.career_portal_microservice_backend.model.user_details.UserDtls;
import com.career_portal_microservice_backend.repository.UserDtlsRepository;
import com.career_portal_microservice_backend.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;
import java.util.HashMap;
import java.util.Map;

//============ 19.6.25 start ========================
@Controller
@CrossOrigin
public class AuthController {

    private final AuthService authService;
    private final UserDtlsRepository userDtlsRepository;

    public AuthController(AuthService authService, UserDtlsRepository userDtlsRepository) {
        this.authService = authService;
        this.userDtlsRepository = userDtlsRepository;
    }

    @GetMapping("/login")
    public String loginPage() {
        return "authentication/login";
    }

    @PostMapping("/auth/register")
    @ResponseBody
    public ResponseEntity<String> register(@RequestBody RegisterRequestDTO request) {
        String result = authService.register(request);
        if (result.equals("Registration successful")) {
            return ResponseEntity.ok(result);
        } else {
            return ResponseEntity.badRequest().body(result);
        }
    }

/*    @GetMapping("/auth/user")
    @ResponseBody
    public UserDtls getCurrentUser(Principal principal) {
        UserDtls user = userDtlsRepository.findByUsername(principal.getName()).orElseThrow(
                () -> new UsernameNotFoundException("Username not found"));
        return user;
    }*/
    @GetMapping("/auth/user")
    @ResponseBody
    public Map<String, Object> getCurrentUser(Principal principal) {
        if (principal == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not authenticated");
        }

        UserDtls user = userDtlsRepository.findByUsername(principal.getName())
                .orElseThrow(() -> new UsernameNotFoundException("Username not found"));

        Map<String, Object> response = new HashMap<>();
        response.put("id", user.getId());
        response.put("username", user.getUsername());
        response.put("email", user.getEmail());
        response.put("career_id", user.getEmployeeBasicInformation().getCareerId());
        System.out.println(response);
        return response;
    }


}
