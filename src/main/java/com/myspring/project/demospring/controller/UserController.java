package com.myspring.project.demospring.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.myspring.project.demospring.service.UserService;

import jakarta.validation.Valid;

import com.myspring.project.demospring.dto.UserRequestDTO;
import com.myspring.project.demospring.dto.UserResponseDTO;
import com.myspring.project.demospring.model.User;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping
    public List<UserResponseDTO> getAll() { 
        List<User> users = userService.findAll();
        return users.stream().map(user -> userService.convertToDTO(user)).toList();
    }

    @GetMapping("/{id}")
    public UserResponseDTO getOne(@PathVariable Long id) { 
        User user = userService.findById(id);
        return userService.convertToDTO(user);
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> create(@Valid @RequestBody UserRequestDTO request) {
        // Converter DTO to Entity
        User userEntity = userService.mapToEntity(request);
        
        // Enregistrer l'utilisateur
        User savedUser = userService.save(userEntity);

        // Converter Entity to DTO
        UserResponseDTO response = userService.convertToDTO(savedUser);
        //return ResponseEntity.ok(response);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
     
    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDTO> update(@PathVariable Long id, @Valid @RequestBody UserRequestDTO request) {
        return ResponseEntity.ok(userService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { userService.delete(id); }
   
}
