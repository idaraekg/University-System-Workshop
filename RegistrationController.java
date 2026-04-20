package com.example.UniversityWorkshopSystem.Controller;

import com.example.UniversityWorkshopSystem.Service.RegistrationService;
import com.example.UniversityWorkshopSystem.dto.Response.RegistrationResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class RegistrationController {

    private final RegistrationService registrationService;

    public RegistrationController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @PostMapping("/workshops/{id}/registrations")
    public ResponseEntity<RegistrationResponse> registerForWorkshop(@PathVariable Long id,
                                                                    Principal principal) {
        RegistrationResponse response = registrationService.registerForWorkshop(id, principal.getName());
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/registrations/{registrationId}")
    public ResponseEntity<String> cancelRegistration(@PathVariable Long registrationId,
                                                     Principal principal) {
        registrationService.cancelRegistration(registrationId, principal.getName(), false);
        return ResponseEntity.ok("Registration cancelled successfully");
    }

    @GetMapping("/me/registrations")
    public ResponseEntity<List<RegistrationResponse>> getMyRegistrations(Principal principal) {
        return ResponseEntity.ok(registrationService.getMyRegistrations(principal.getName()));
    }
}