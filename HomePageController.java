package com.example.UniversityWorkshopSystem.Controller;

import com.example.UniversityWorkshopSystem.Model.WorkshopStatus;
import com.example.UniversityWorkshopSystem.Service.WorkshopService;
import com.example.UniversityWorkshopSystem.dto.Response.WorkshopResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomePageController {

    private final WorkshopService workshopService;

    public HomePageController(WorkshopService workshopService) {
        this.workshopService = workshopService;
    }

    @GetMapping("/")
    public String showHomePage(Model model) {
        List<WorkshopResponse> visibleWorkshops = workshopService.getAllWorkshops()
                .stream()
                .filter(workshop -> workshop.getStatus() != WorkshopStatus.CANCELLED)
                .toList();

        model.addAttribute("workshops", visibleWorkshops);
        return "home";
    }
}