package com.guvi.hospitalManagement.ConfigSecurity;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Collection;

@Component
public class CustomAuthenticationSuccessHandler
        implements AuthenticationSuccessHandler {

 @Override
 public void onAuthenticationSuccess(HttpServletRequest request,
                                     HttpServletResponse response,
                                     Authentication authentication) throws  IOException {

 String redirectURL = request.getContextPath();

 Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();

 for (GrantedAuthority authority : authorities) {
 String role = authority.getAuthority();

 if (role.equals("ADMIN")) {
 redirectURL += "/admin";
 break;
 } else if (role.equals("USER")) {
 redirectURL += "/home";
 break;
 } else if (role.equals("DOCTOR")) {
 redirectURL += "/doctor";
 break;
 }
 }

 response.sendRedirect(redirectURL);
 }

}
