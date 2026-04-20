package com.example.UniversityWorkshopSystem.Controller;

import com.example.UniversityWorkshopSystem.Service.RegistrationService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class RegistrationsPageController {

    private final RegistrationService registrationService;

    public RegistrationsPageController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @GetMapping("/my/registrations")
    public String myRegistrations(Authentication authentication, Model model) {
        String userEmail = authentication.getName();
        model.addAttribute("registrations", registrationService.getMyRegistrations(userEmail));
        return "my-registrations";
    }

    @PostMapping("/my/registrations/{id}/cancel")
    public String cancelMyRegistration(@PathVariable Long id, Authentication authentication) {
        String userEmail = authentication.getName();
        registrationService.cancelRegistration(id, userEmail, false);
        return "redirect:/my/registrations";
    }
}