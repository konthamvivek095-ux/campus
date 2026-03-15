package com.campus.todoapp.service;

import java.util.List;
import com.campus.todoapp.model.Todo;

public interface TodoService {
    Todo save(Todo todo);
    List<Todo> getAll();
    Todo update(Long id, Todo todo);
void delete(Long id);

}


