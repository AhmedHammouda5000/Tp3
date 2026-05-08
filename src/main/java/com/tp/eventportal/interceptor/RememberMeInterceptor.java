package com.tp.eventportal.interceptor;

import com.tp.eventportal.model.User;
import com.tp.eventportal.service.UserService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class RememberMeInterceptor implements HandlerInterceptor {

    private final UserService userService;

    public RememberMeInterceptor(UserService userService) {
        this.userService = userService;
    }

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) {

        HttpSession session = request.getSession();

        if (session.getAttribute("currentUser") != null) {
            return true;
        }

        Cookie[] cookies = request.getCookies();

        if (cookies == null) {
            return true;
        }

        for (Cookie cookie : cookies) {
            if ("rememberUserId".equals(cookie.getName())) {
                try {
                    Long userId = Long.parseLong(cookie.getValue());
                    User user = userService.findById(userId);

                    if (user != null) {
                        session.setAttribute("currentUser", user);
                    }

                } catch (NumberFormatException ignored) {
                }
            }
        }

        return true;
    }
}