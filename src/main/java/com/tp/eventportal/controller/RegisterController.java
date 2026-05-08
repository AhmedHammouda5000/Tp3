package com.tp.eventportal.controller;

import com.tp.eventportal.model.User;
import com.tp.eventportal.service.UserService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RegisterController {

    private final UserService userService;

    public RegisterController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/register")
    public String showRegisterForm(HttpSession session, Model model) {
        User currentUser = (User) session.getAttribute("currentUser");

        if (currentUser != null) {
            return "redirect:/home";
        }

        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String processRegister(
            @Valid User user,
            BindingResult result,
            Model model,
            HttpSession session
    ) {
        User currentUser = (User) session.getAttribute("currentUser");

        if (currentUser != null) {
            return "redirect:/home";
        }

        if (result.hasErrors()) {
            return "register";
        }

        boolean registered = userService.register(user);

        if (!registered) {
            model.addAttribute("emailError", "Cet email existe déjà.");
            return "register";
        }

        model.addAttribute("successMessage", "Compte créé avec succès. Vous pouvez vous connecter.");
        return "login";
    }
}