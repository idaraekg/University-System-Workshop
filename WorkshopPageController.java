package com.example.UniversityWorkshopSystem.Controller;

import com.example.UniversityWorkshopSystem.Model.WorkshopStatus;
import com.example.UniversityWorkshopSystem.Service.RegistrationService;
import com.example.UniversityWorkshopSystem.Service.WorkshopService;
import com.example.UniversityWorkshopSystem.dto.Response.WorkshopResponse;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/workshops")
public class WorkshopPageController {

    private final WorkshopService workshopService;
    private final RegistrationService registrationService;

    public WorkshopPageController(WorkshopService workshopService,
                                  RegistrationService registrationService) {
        this.workshopService = workshopService;
        this.registrationService = registrationService;
    }

    @GetMapping("/{id}")
    public String showWorkshopDetails(@PathVariable Long id,
                                      Model model,
                                      Authentication authentication,
                                      RedirectAttributes redirectAttributes) {
        WorkshopResponse workshop = workshopService.getWorkshopById(id);

        if (workshop.getStatus() == WorkshopStatus.CANCELLED) {
            redirectAttributes.addFlashAttribute("errorMessage", "This workshop has been cancelled.");
            return "redirect:/";
        }

        model.addAttribute("workshop", workshop);
        return "workshop-details";
    }

    @PostMapping("/{id}/register")
    public String registerForWorkshop(@PathVariable Long id,
                                      Authentication authentication,
                                      RedirectAttributes redirectAttributes) {
        WorkshopResponse workshop = workshopService.getWorkshopById(id);

        if (workshop.getStatus() == WorkshopStatus.CANCELLED) {
            redirectAttributes.addFlashAttribute("errorMessage", "You cannot register for a cancelled workshop.");
            return "redirect:/";
        }

        String userEmail = authentication.getName();
        registrationService.registerForWorkshop(id, userEmail);
        redirectAttributes.addFlashAttribute("successMessage", "Successfully registered for workshop.");
        return "redirect:/my/registrations";
    }
}