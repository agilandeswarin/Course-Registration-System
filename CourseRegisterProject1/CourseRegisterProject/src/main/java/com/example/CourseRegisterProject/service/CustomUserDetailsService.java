package com.example.CourseRegisterProject.service;


import com.example.CourseRegisterProject.model.Users;
import com.example.CourseRegisterProject.repository.UsersRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UsersRepo usersRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Users users=usersRepo.findByUserName(username).orElseThrow(()
                ->new UsernameNotFoundException("Username not found"));


        return new org.springframework.security.core.userdetails.User(
                users.getUserName(),
                users.getPassword(),
                users.getRoles().stream().map(role ->
                        new SimpleGrantedAuthority("ROLE_" +role.getName()))
                        .collect(Collectors.toList()));
    }
}
