package com.campus.todoapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.campus.todoapp.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
