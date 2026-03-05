package com.campus.todoapp.util;

import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import com.campus.todoapp.model.Todo;
import com.campus.todoapp.repository.TodoRepository;

@Component
@RequiredArgsConstructor
public class DataInitializer {

    private final TodoRepository repository;

    @PostConstruct
    public void loadData() {
        if (repository.count() == 0) {
            repository.save(new Todo(null, "Learn Spring Boot", "Complete REST API", false));
        }
    }
}

