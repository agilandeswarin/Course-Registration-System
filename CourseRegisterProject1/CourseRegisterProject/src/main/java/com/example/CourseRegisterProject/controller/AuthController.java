package com.example.CourseRegisterProject.controller;


import com.example.CourseRegisterProject.dto.LoginRequest;
import com.example.CourseRegisterProject.dto.RegisterRequest;
import com.example.CourseRegisterProject.model.Role;
import com.example.CourseRegisterProject.model.Users;
import com.example.CourseRegisterProject.repository.RoleRepo;
import com.example.CourseRegisterProject.repository.UsersRepo;
import com.example.CourseRegisterProject.security.JwtUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/api")
public class AuthController {

        private final UsersRepo usersRepo;
        private final RoleRepo roleRepo;
        private final PasswordEncoder passwordEncoder;
        private final AuthenticationManager authenticationManager;
        private final JwtUtil jwtUtil;


    public AuthController(UsersRepo usersRepo, RoleRepo roleRepo, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtUtil jwtUtil) {
        this.usersRepo = usersRepo;
        this.roleRepo = roleRepo;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<?>register(@RequestBody RegisterRequest request) {

        if (usersRepo.findByUserName(request.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("UserName already exists");

        }

        Users users = new Users();
        users.setUserName(request.getUsername());

        users.setPassword(passwordEncoder.encode(request.getPassword()));

        Set<Role> roles = new HashSet<>();

        for (String roleName : request.getRoles()) {

            Role role = roleRepo.findByName(roleName).orElseThrow(() -> new IllegalArgumentException("Role not found"));

            roles.add(role);
        }
            users.setRoles(roles);
            usersRepo.save(users);

            return ResponseEntity.status(HttpStatus.CREATED).body("Register Successfully");
        }


        @PostMapping("/login")

    public ResponseEntity<?>login(@RequestBody LoginRequest loginRequest){

        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getUsername()
                ,loginRequest.getPassword()));

        String token=jwtUtil.generateToken(loginRequest.getUsername());

            return ResponseEntity.ok(Map.of("Message","Login successfully",
                    "Token", token ));
        }

}
