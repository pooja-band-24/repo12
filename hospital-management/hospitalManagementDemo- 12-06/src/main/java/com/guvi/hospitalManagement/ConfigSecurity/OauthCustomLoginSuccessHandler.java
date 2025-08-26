package com.guvi.hospitalManagement.ConfigSecurity;

import java.io.IOException;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@Component
public class OauthCustomLoginSuccessHandler implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {
        System.out.println("OAuth2 login success handler triggered");

        // Check if the user has the "PATIENT" role
        boolean isPatient = authentication.getAuthorities().stream()
                .anyMatch(auth -> auth.getAuthority().equals("USER"));

        if (isPatient) {
            // Proceed to user home page
            response.sendRedirect("/home");
        } else {
            // Optionally invalidate session and redirect to access denied
            request.getSession().invalidate();
            response.sendRedirect("/login"); // or "/index" or logout
        }
    }
}
