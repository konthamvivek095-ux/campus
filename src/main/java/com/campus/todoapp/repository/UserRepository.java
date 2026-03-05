package com.campus.todoapp.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.campus.todoapp.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}

