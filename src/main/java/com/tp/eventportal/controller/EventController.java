package com.tp.eventportal.controller;

import com.tp.eventportal.model.Event;
import com.tp.eventportal.model.User;
import com.tp.eventportal.service.EventService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Locale;

@Controller
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping("/events")
    public String showEventsPage(HttpSession session, Model model, Locale locale) {

        User currentUser = (User) session.getAttribute("currentUser");

        if (currentUser == null) {
            return "redirect:/login";
        }

        List<Event> events = eventService.getAllEvents();

        model.addAttribute("events", events);
        model.addAttribute("currentUser", currentUser);
        model.addAttribute("keyword", "");
        model.addAttribute("lang", locale.getLanguage());

        return "events";
    }

    @GetMapping("/events/search")
    public String searchEvents(
            @RequestParam(value = "keyword", required = false) String keyword,
            HttpSession session,
            Model model,
            Locale locale
    ) {
        User currentUser = (User) session.getAttribute("currentUser");

        if (currentUser == null) {
            return "redirect:/login";
        }

        List<Event> events = eventService.searchEvents(keyword);

        model.addAttribute("events", events);
        model.addAttribute("currentUser", currentUser);
        model.addAttribute("keyword", keyword);
        model.addAttribute("lang", locale.getLanguage());

        return "events";
    }
}