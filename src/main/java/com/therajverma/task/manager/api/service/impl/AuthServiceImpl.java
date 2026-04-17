package com.therajverma.task.manager.api.service.impl;

import com.therajverma.task.manager.api.entity.Role;
import com.therajverma.task.manager.api.entity.User;
import com.therajverma.task.manager.api.payload.LoginDto;
import com.therajverma.task.manager.api.payload.RegisterDto;
import com.therajverma.task.manager.api.repository.RoleRepository;
import com.therajverma.task.manager.api.repository.UserRepository;
import com.therajverma.task.manager.api.service.AuthService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.io.ObjectInput;
import java.util.Set;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;


    public AuthServiceImpl(UserRepository userRepository,
                           RoleRepository roleRepository,
                           PasswordEncoder passwordEncoder,
                           AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
    }


    @Override
    public Object login(LoginDto loginDto) {


        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginDto.getUsernameOrEmail(),
                        loginDto.getPassword()
                )
        );

        // set security context
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // fetch user from DB
        User user = userRepository
                .findByUsernameOrEmail(
                        loginDto.getUsernameOrEmail(),
                        loginDto.getUsernameOrEmail()
                )
                .orElseThrow(() -> new RuntimeException("User not found"));


        return user;
    }


    @Override
    public String register(RegisterDto registerDto) {

        // check username
        if (userRepository.existsByUsername(registerDto.getUsername())) {
            return "Username already exists";
        }

        // check email
        if (userRepository.existsByEmail(registerDto.getEmail())) {
            return "Email already exists";
        }

        // create user
        User user = new User();
        user.setUsername(registerDto.getUsername());
        user.setEmail(registerDto.getEmail());


        user.setPasswordHash(passwordEncoder.encode(registerDto.getPassword()));


        Role role = roleRepository.findByName("ROLE_USER")
                .orElseThrow(() -> new RuntimeException("Role not found"));

        user.setRoles(Set.of(role));

        // save user
        userRepository.save(user);

        return "User registered successfully";
    }
}