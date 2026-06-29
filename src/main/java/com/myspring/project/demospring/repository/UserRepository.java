package com.myspring.project.demospring.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.myspring.project.demospring.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    // Les méthodes CRUD de base sont déjà incluses (save, findAll, findById, etc.)
    Optional<User> findByEmail(String email);
}
