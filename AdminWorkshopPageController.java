package com.example.UniversityWorkshopSystem.Controller;

import com.example.UniversityWorkshopSystem.Service.RegistrationService;
import com.example.UniversityWorkshopSystem.Service.WorkshopService;
import com.example.UniversityWorkshopSystem.dto.Request.CreateWorkshopRequest;
import com.example.UniversityWorkshopSystem.dto.Request.UpdateWorkshopRequest;
import com.example.UniversityWorkshopSystem.dto.Response.WorkshopResponse;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/workshops")
public class AdminWorkshopPageController {

    private final WorkshopService workshopService;
    private final RegistrationService registrationService;

    public AdminWorkshopPageController(WorkshopService workshopService,
                                       RegistrationService registrationService) {
        this.workshopService = workshopService;
        this.registrationService = registrationService;
    }

    @GetMapping
    public String showAdminWorkshops(Model model) {
        model.addAttribute("workshops", workshopService.getAllWorkshops());
        return "admin-workshops";
    }

    @GetMapping("/new")
    public String showWorkshopForm(Model model) {
        if (!model.containsAttribute("workshop")) {
            model.addAttribute("workshop", new CreateWorkshopRequest());
        }
        return "admin-workshop-form";
    }

    @PostMapping
    public String createWorkshop(@Valid @ModelAttribute("workshop") CreateWorkshopRequest request,
                                 BindingResult bindingResult,
                                 RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "admin-workshop-form";
        }

        workshopService.createWorkshop(request);
        redirectAttributes.addFlashAttribute("successMessage", "Workshop created successfully.");
        return "redirect:/admin/workshops";
    }

    @GetMapping("/{id}/edit")
    public String showEditWorkshopForm(@PathVariable Long id, Model model) {
        if (!model.containsAttribute("workshop")) {
            WorkshopResponse workshop = workshopService.getWorkshopById(id);

            UpdateWorkshopRequest request = new UpdateWorkshopRequest();
            request.setTitle(workshop.getTitle());
            request.setDescription(workshop.getDescription());
            request.setLocation(workshop.getLocation());
            request.setStartDateTime(workshop.getStartDateTime());
            request.setTotalSeats(workshop.getTotalSeats());

            model.addAttribute("workshop", request);
        }

        model.addAttribute("workshopId", id);
        return "admin-workshop-edit-form";
    }

    @PostMapping("/{id}/edit")
    public String updateWorkshop(@PathVariable Long id,
                                 @Valid @ModelAttribute("workshop") UpdateWorkshopRequest request,
                                 BindingResult bindingResult,
                                 Model model,
                                 RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("workshopId", id);
            return "admin-workshop-edit-form";
        }

        workshopService.updateWorkshop(id, request);
        redirectAttributes.addFlashAttribute("successMessage", "Workshop updated successfully.");
        return "redirect:/admin/workshops";
    }

    @PostMapping("/{id}/cancel")
    public String cancelWorkshop(@PathVariable Long id,
                                 RedirectAttributes redirectAttributes) {
        workshopService.cancelWorkshop(id);
        redirectAttributes.addFlashAttribute("successMessage", "Workshop cancelled successfully.");
        return "redirect:/admin/workshops";
    }

    @GetMapping("/{id}/registrations")
    public String showWorkshopRegistrations(@PathVariable Long id, Model model) {
        model.addAttribute("registrations", workshopService.getRegistrationsForWorkshop(id));
        model.addAttribute("workshopId", id);
        return "admin-registrations";
    }

    @PostMapping("/{workshopId}/registrations/{registrationId}/cancel")
    public String cancelRegistrationAsAdmin(@PathVariable Long workshopId,
                                            @PathVariable Long registrationId,
                                            Authentication authentication,
                                            RedirectAttributes redirectAttributes) {
        registrationService.cancelRegistration(registrationId, authentication.getName(), true);
        redirectAttributes.addFlashAttribute("successMessage", "Registration cancelled successfully.");
        return "redirect:/admin/workshops/" + workshopId + "/registrations";
    }
}