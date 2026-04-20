package com.example.UniversityWorkshopSystem.Controller;

import com.example.UniversityWorkshopSystem.Service.WorkshopService;
import com.example.UniversityWorkshopSystem.dto.Request.CreateWorkshopRequest;
import com.example.UniversityWorkshopSystem.dto.Request.UpdateWorkshopRequest;
import com.example.UniversityWorkshopSystem.dto.Response.RegistrationResponse;
import com.example.UniversityWorkshopSystem.dto.Response.WorkshopResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/workshops")
public class AdminWorkshopController {

    private final WorkshopService workshopService;
    private final com.example.UniversityWorkshopSystem.Service.RegistrationService registrationService;

    public AdminWorkshopController(WorkshopService workshopService,
                                   com.example.UniversityWorkshopSystem.Service.RegistrationService registrationService) {
        this.workshopService = workshopService;
        this.registrationService = registrationService;
    }

    @PostMapping
    public ResponseEntity<WorkshopResponse> createWorkshop(@Valid @RequestBody CreateWorkshopRequest request) {
        WorkshopResponse response = workshopService.createWorkshop(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<WorkshopResponse> updateWorkshop(@PathVariable Long id,
                                                           @Valid @RequestBody UpdateWorkshopRequest request) {
        return ResponseEntity.ok(workshopService.updateWorkshop(id, request));
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<String> cancelWorkshop(@PathVariable Long id) {
        workshopService.cancelWorkshop(id);
        return ResponseEntity.ok("Workshop cancelled successfully");
    }

    @GetMapping("/{id}/registrations")
    public ResponseEntity<List<RegistrationResponse>> getRegistrationsForWorkshop(@PathVariable Long id) {
        return ResponseEntity.ok(workshopService.getRegistrationsForWorkshop(id));
    }
}