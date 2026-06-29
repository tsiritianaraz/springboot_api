package com.myspring.project.demospring;

import com.myspring.project.demospring.model.User;
import com.myspring.project.demospring.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {
    private final PasswordEncoder passwordEncoder;  

    public DataInitializer(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }
    
    @Bean
    public CommandLineRunner initData(UserRepository userRepository) {
        return args -> {
            if (userRepository.count() > 0) {
                System.out.println("Données déjà insérées !");
                return;
            }
            User u1 = new User();
            u1.setName("Alice");
            u1.setEmail("alice@example.com");
            u1.setPassword(passwordEncoder.encode("azerty123"));
            
            User u2 = new User();
            u2.setName("Bob");
            u2.setEmail("bob@example.com");
            u2.setPassword(passwordEncoder.encode("qwerty123"));

            userRepository.save(u1);
            userRepository.save(u2);
            
            System.out.println("Données fictives insérées !");
        };
    }
}