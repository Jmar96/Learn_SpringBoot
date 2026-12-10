package com.example.todo_api.controller;


import com.example.todo_api.model.Todo;
import com.example.todo_api.repository.TodoRepository;
import com.example.todo_api.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
public class TodoController {

//    @Autowired
//    private TodoRepository repository;

    private final TodoService service;
    private final TodoRepository todoRepository;

    // TodoService na ang naka-inject dito, hindi na TodoRepository
    public TodoController(TodoService service, TodoRepository todoRepository) {
        this.service = service;
        this.todoRepository = todoRepository;
    }


    // 1. Create (POST)
    @PostMapping
    public Todo createTodo(@RequestBody Todo todo){
//        return repository.save(todo);

        return service.createTodo((todo));
    }

    // 2. Read All (GET)
    @GetMapping
    public List<Todo> getAllTodos(){
//        return repository.findAll();

        return service.getAllTodos();
    }

    // 3. Update (PUT)
    @PutMapping("/{id}")
    public Todo updateTodo(@PathVariable Long id, @RequestBody Todo updatedTodo){
//        Todo existing = repository.findById(id).orElseThrow();
//        existing.setTask(updatedTodo.getTask());
//        existing.setCompleted(updatedTodo.isCompleted());
//        return repository.save(existing);

        return service.updateTodo(id, updatedTodo);
    }

    // 4. Delete (DELTE)
    @DeleteMapping("/{id}")
    public String deleteTodo(@PathVariable Long id) {
//        repository.deleteById(id);
//        return "Deleted Todo Id: " + id;

        service.deleteTodo(id);
        return "Deleted Todo Id: " + id;
    }




}
