package com.tp.eventportal.controller;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.Locale;

@ControllerAdvice
public class GlobalModelAttributes {

    @ModelAttribute("lang")
    public String lang(Locale locale) {
        return locale.getLanguage();
    }

    @ModelAttribute("dir")
    public String direction(Locale locale) {
        if ("ar".equals(locale.getLanguage())) {
            return "rtl";
        }
        return "ltr";
    }
}