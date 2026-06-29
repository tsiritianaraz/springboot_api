package com.myspring.project.demospring.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.myspring.project.demospring.dto.UserRequestDTO;
import com.myspring.project.demospring.dto.UserResponseDTO;
import com.myspring.project.demospring.model.User;
import com.myspring.project.demospring.repository.UserRepository;

import java.util.List;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException{
        return repository.findByEmail(email)
        .orElseThrow(() -> new UsernameNotFoundException("Utilisateur non trouvé"));
    }

    public List<User> findAll() {
        return repository.findAll();
    }

    public User findById(Long id) {
        return repository.findById(id)
       .orElseThrow(() -> new RuntimeException("L'utilisateur avec l'ID " + id + " n'existe pas"));
    }

    public User save(User user) {
        //Hachage du mot de passe avant sauvegarde
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);
        return repository.save(user);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public UserResponseDTO update(Long id, UserRequestDTO request) {
        User existingUser = repository.findById(id)
        .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
        existingUser.setName(request.getName());
        existingUser.setEmail(request.getEmail());

        //Hachage du mot de passe avant sauvegarde
        if (request.getPassword() != null && !request.getPassword().isEmpty()) {
            String encodedPassword = passwordEncoder.encode(request.getPassword());
            existingUser.setPassword(encodedPassword);
        }

        User updatedUser = repository.save(existingUser);

        return convertToDTO(updatedUser);
    }

    // Convert Entity to DTO

    public UserResponseDTO convertToDTO(User user) {
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        return dto;
    }

    // Convert DTO to Entity
    public User mapToEntity(UserRequestDTO dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword()); // En production, il faudra hasher ce mot de passe !
        return user;
    }
}
