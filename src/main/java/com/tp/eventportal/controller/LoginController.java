package com.tp.eventportal.controller;

import com.tp.eventportal.model.User;
import com.tp.eventportal.service.UserService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    private final UserService userService;

    public LoginController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/login")
    public String showLoginForm(HttpSession session) {
        User currentUser = (User) session.getAttribute("currentUser");

        if (currentUser != null) {
            return "redirect:/home";
        }

        return "login";
    }

    @PostMapping("/login")
    public String processLogin(
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            HttpSession session,
            HttpServletResponse response,
            Model model
    ) {
        User currentUser = (User) session.getAttribute("currentUser");

        if (currentUser != null) {
            return "redirect:/home";
        }

        User user = userService.login(email, password);

        if (user == null) {
            model.addAttribute("loginError", "Email ou mot de passe incorrect.");
            return "login";
        }

        session.setAttribute("currentUser", user);

        Cookie rememberCookie = new Cookie("rememberUserId", user.getId().toString());
        rememberCookie.setMaxAge(7 * 24 * 60 * 60);
        rememberCookie.setPath("/");
        response.addCookie(rememberCookie);

        return "redirect:/home";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session, HttpServletResponse response) {
        session.invalidate();

        Cookie rememberCookie = new Cookie("rememberUserId", "");
        rememberCookie.setMaxAge(0);
        rememberCookie.setPath("/");
        response.addCookie(rememberCookie);

        return "redirect:/login";
    }
}