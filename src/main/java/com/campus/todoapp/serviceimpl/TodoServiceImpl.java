package com.campus.todoapp.serviceimpl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import com.campus.todoapp.model.Todo;
import com.campus.todoapp.repository.TodoRepository;
import com.campus.todoapp.service.TodoService;

@Service
@RequiredArgsConstructor
public class TodoServiceImpl implements TodoService {

    private final TodoRepository repository;

    @Override
    public Todo save(Todo todo) {
        return repository.save(todo);
    }

    @Override
    public List<Todo> getAll() {
        return repository.findAll();
    }
}
