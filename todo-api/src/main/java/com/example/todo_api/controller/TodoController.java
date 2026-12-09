package com.example.todo_api.controller;


import com.example.todo_api.model.Todo;
import com.example.todo_api.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
public class TodoController {

    @Autowired
    private TodoRepository repository;

    // 1. Create (POST)
    @PostMapping
    public Todo createTodo(@RequestBody Todo todo){
        return repository.save(todo);
    }

    // 2. Read All (GET)
    @GetMapping
    public List<Todo> getAllTodos(){
        return repository.findAll();
    }

    // 3. Update (PUT)
    @PutMapping("/{id}")
    public Todo updateTodo(@PathVariable Long id, @RequestBody Todo updatedTodo){
        Todo existing = repository.findById(id).orElseThrow();
        existing.setTask(updatedTodo.getTask());
        existing.setCompleted(updatedTodo.isCompleted());
        return repository.save(existing);
    }

    // 4. Delete (DELTE)
    @DeleteMapping("/{id}")
    public String deleteTodo(@PathVariable Long id) {
        repository.deleteById(id);
        return "Deleted Todo Id: " + id;
    }




}
