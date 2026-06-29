package com.myspring.project.demospring.controller;

import com.myspring.project.demospring.dto.UserRequestDTO;
import com.myspring.project.demospring.dto.UserResponseDTO;
import com.myspring.project.demospring.model.User;
import com.myspring.project.demospring.repository.UserRepository;
import com.myspring.project.demospring.security.JwtService;
import com.myspring.project.demospring.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    // @PostMapping("/register")
    // public ResponseEntity<UserResponseDTO> register(@RequestBody UserRequestDTO request) {
    //     return ResponseEntity.ok(userService.register(request));
    // }

    @PostMapping("/register")
    public UserResponseDTO register(@Valid @RequestBody UserRequestDTO request) {
        // 1. Vérifier si l'email existe déjà (très important !)
        if (repository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Cet email est déjà utilisé.");
        }

        // 2. Mapper le DTO vers l'entité User
       User userEntity = userService.mapToEntity(request);
        
        // 3. Hacher le mot de passe (CRUCIAL)
        userEntity.setPassword(passwordEncoder.encode(request.getPassword()));
        
        // 4. Sauvegarder
        User savedUser = repository.save(userEntity);
        
        // 5. Retourner le DTO de réponse
        return userService.convertToDTO(savedUser);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserRequestDTO request) {
        // Authentification via Spring Security
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );
        
        // Si tout est OK, on génère le token
        String token = jwtService.generateToken(request.getEmail());
        return ResponseEntity.ok(token);
    }
}