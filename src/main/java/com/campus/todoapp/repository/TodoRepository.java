package com.campus.todoapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.campus.todoapp.model.Todo;

public interface TodoRepository extends JpaRepository<Todo, Long> {
}


