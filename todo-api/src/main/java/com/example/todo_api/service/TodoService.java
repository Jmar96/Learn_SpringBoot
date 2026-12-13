package com.example.todo_api.service;

import com.example.todo_api.dto.TodoRequest;
import com.example.todo_api.dto.TodoResponse;
import com.example.todo_api.exception.ResourceNotFoundException;
import com.example.todo_api.model.AppUser;
import com.example.todo_api.model.Todo;
import com.example.todo_api.repository.AppUserRepository;
import com.example.todo_api.repository.TodoRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    private final TodoRepository repository;
    private final AppUserRepository userRepository;

    //Constructor Injection (mas recommended than @Autowired sa field)
    public TodoService(TodoRepository repository, AppUserRepository userRepository) {
        this.repository = repository;
        this.userRepository = userRepository;
    }

    public TodoResponse createTodo(TodoRequest request) {
        // New (implementing DTO and Exceptions
        if (request.task() == null || request.task().trim().isEmpty()) {
            throw new IllegalArgumentException("Hindi pwedeng blangko ang task!");
        }

        AppUser currentUser = getCurrentUser();

        // 1. Convert DTO -> Entity
        Todo todo = new Todo();
        todo.setTask(request.task().trim());
        todo.setCompleted(request.completed());
        todo.setUser(currentUser);

        // 2. Save sa PostgreSQL
        Todo saved = repository.save(todo);

        // 3. Convert Entity -> Response DTO
        return mapToResponse(saved);
    }

    public List<TodoResponse> getAllTodos() {
        String username = getCurrentUsername();
        return repository.findAllByUserUsername(username)
                .stream()
                .map(this::mapToResponse) // Java Stream para i-convert lahat ng items sa DTO
                .toList();
    }

    public TodoResponse updateTodo(Long id, TodoRequest request) {
        String username = getCurrentUsername();
        Todo existing = repository.findByIdAndUserUsername(id, username)
                .orElseThrow(() -> new ResourceNotFoundException("Walang Todo na may ID: " + id));

        if (request.task() == null || request.task().trim().isEmpty()) {
            throw new IllegalArgumentException("Hindi pwedeng blangko ang task!");
        }

        existing.setTask(request.task().trim());
        existing.setCompleted(request.completed());

        Todo updated = repository.save(existing);
        return mapToResponse(updated);
    }

    public void deleteTodo(Long id) {
        String username = getCurrentUsername();
        Todo existing = repository.findByIdAndUserUsername(id, username)
                .orElseThrow(() -> new ResourceNotFoundException("Hindi ma-delete, walang Todo na may ID: " + id));

        repository.delete(existing);
    }

    private String getCurrentUsername() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }

    private AppUser getCurrentUser() {
        String username = getCurrentUsername();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Hindi mahanap ang user: " + username));
    }

    // Helper method para hindi paulit-ulit ang conversion
    private TodoResponse mapToResponse(Todo todo) {
        return new TodoResponse(todo.getId(), todo.getTask(), todo.isCompleted());
    }
}
