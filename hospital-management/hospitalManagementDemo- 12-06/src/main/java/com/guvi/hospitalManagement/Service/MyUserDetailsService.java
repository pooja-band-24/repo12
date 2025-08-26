package com.guvi.hospitalManagement.Service;


import com.guvi.hospitalManagement.Entity.User;
import com.guvi.hospitalManagement.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class MyUserDetailsService implements UserDetailsService {

 @Autowired
 private UserRepository repository; // Your JPA repository


 @Override
 public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
  User user = repository.findByemail(username)

          .orElseThrow(() -> new UsernameNotFoundException("User not found"));

  return new org.springframework.security.core.userdetails.User(
          user.getEmail(), // or user.getUsername()
          user.getPassword(),
          user.getRole().stream()
                  .map(role -> new SimpleGrantedAuthority( role.getClass().getName()))
                  .collect(Collectors.toList())
  );


 }
}

