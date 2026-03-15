package com.campus.todoapp.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.campus.todoapp.model.Todo;
import com.campus.todoapp.service.TodoService;

@RestController
@RequestMapping("/api/todos")
@RequiredArgsConstructor
public class TodoController {

    private final TodoService service;

    // CREATE
    @PostMapping
    public Todo create(@RequestBody Todo todo) {
        return service.save(todo);
    }

    // READ
    @GetMapping
    public List<Todo> getAll() {
        return service.getAll();
    }

    // UPDATE
    @PutMapping("/{id}")
    public Todo update(@PathVariable Long id, @RequestBody Todo todo) {
        return service.update(id, todo);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Todo deleted successfully";
    }
}
