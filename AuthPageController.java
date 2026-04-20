package com.example.UniversityWorkshopSystem.Controller;

import com.example.UniversityWorkshopSystem.Service.UserService;
import com.example.UniversityWorkshopSystem.dto.Request.LoginRequest;
import com.example.UniversityWorkshopSystem.dto.Request.RegisterUserRequest;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthPageController {

    private final UserService userService;

    public AuthPageController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/login")
    public String showLoginPage(Model model){
        model.addAttribute("loginRequest", new LoginRequest());
        return "login";
    }

    @GetMapping("/register")
    public String showRegisterPage(Model model){
        model.addAttribute("user", new RegisterUserRequest());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@Valid @ModelAttribute("user") RegisterUserRequest request, BindingResult result){
        if (result.hasErrors()){
            return "register";
        }

        userService.registerUser(request);
        return "redirect:/login";
    }
}
