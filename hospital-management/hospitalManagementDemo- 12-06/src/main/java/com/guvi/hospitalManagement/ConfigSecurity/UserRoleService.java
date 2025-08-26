package com.guvi.hospitalManagement.ConfigSecurity;

import com.guvi.hospitalManagement.Entity.User;
import com.guvi.hospitalManagement.Repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.Optional;
import java.util.stream.Collectors;

public class UserRoleService implements UserDetailsService {

    //injecting the repo layer
    @Autowired
    private UserRepository repository;
    //use this method to load the user details
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user = repository.findByemail(username)

                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        user.getRole().forEach(role -> System.out.println("Role: " + role.getName()));

        System.out.println("User==="+user.getName()+"---- role-----"+ user.getRole());

        return new org.springframework.security.core.userdetails.User(
                 user.getEmail(), // or user.getUsername()
                 user.getPassword(),
                 user.getRole().stream().
               map(role -> new SimpleGrantedAuthority("ROLE_" + role.getName()))
             //.map(role -> new SimpleGrantedAuthority( role.getName()))
 .collect(Collectors.toList())
 );

    }
}
