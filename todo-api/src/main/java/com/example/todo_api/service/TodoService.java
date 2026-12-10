package com.example.todo_api.service;


import com.example.todo_api.dto.TodoRequest;
import com.example.todo_api.dto.TodoResponse;
import com.example.todo_api.exception.ResourceNotFoundException;
import com.example.todo_api.model.Todo;
import com.example.todo_api.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {
    private final TodoRepository repository;

    //Constructor Injection (mas recommended than @Autowired sa field)
    public TodoService(TodoRepository repository){
        this.repository = repository;
    }

    // Helper method para hindi paulit-ulit ang conversion
    private TodoResponse mapToResponse(Todo todo) {
        return new TodoResponse(todo.getId(), todo.getTask(), todo.isCompleted());
    }

    public TodoResponse createTodo(TodoRequest request){
        // New (implementing DTO and Exceptions
        if (request.task() == null || request.task().trim().isEmpty()) {
            throw new IllegalArgumentException("Can't allow blank task!");
        }

        // 1. Convert DTO -> Entity
        Todo todo = new Todo();
        todo.setTask(request.task());
        todo.setCompleted(request.completed());

        // 2. Save sa PostgreSQL
        Todo saved = repository.save(todo);

        // 3. Convert Entity -> Response DTO
        return mapToResponse(saved);
    }

    public List<TodoResponse> getAllTodos() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse) // Java Stream para i-convert lahat ng items sa DTO
                .toList();
    }

    public TodoResponse updateTodo(Long id, TodoRequest request) {
        Todo existing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No Todo with this ID: " + id));

        if (request.task() == null || request.task().trim().isEmpty()) {
            throw new IllegalArgumentException("Can't allow blank task!");
        }

        existing.setTask(request.task());
        existing.setCompleted(request.completed());

        Todo updated = repository.save(existing);
        return mapToResponse(updated);
    }

    public void deleteTodo(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Can't delete, no Todo with this ID: " + id);
        }
        repository.deleteById(id);
    }




}
