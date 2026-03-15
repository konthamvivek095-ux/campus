package com.campus.todoapp.util;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.campus.todoapp.model.Todo;
import com.campus.todoapp.repository.TodoRepository;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final TodoRepository todoRepository;

    @Override
    public void run(String... args) throws Exception {

        todoRepository.save(new Todo(null,"Learn Spring Boot","Finish CRUD APIs","PENDING"));
        todoRepository.save(new Todo(null,"Build React Frontend","Connect with Backend","IN_PROGRESS"));
        todoRepository.save(new Todo(null,"Submit Project","Upload to GitHub","COMPLETED"));
    }
}
