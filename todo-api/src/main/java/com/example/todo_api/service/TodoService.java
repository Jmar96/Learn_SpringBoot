package com.example.todo_api.service;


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

    public Todo createTodo(Todo todo){
        //Example ng Business logic / Validation sa Service layer:
        if (todo.getTask() == null || todo.getTask().trim().isEmpty()) {
            throw new IllegalArgumentException("Task can't be blank!");
        }
        return repository.save(todo);
    }

    public List<Todo> getAllTodos(){
        return repository.findAll();
    }

    public Todo updateTodo(Long id, Todo updatedTodo){
        Todo existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found with id:" + id));
        existing.setTask(updatedTodo.getTask());
        existing.setCompleted(updatedTodo.isCompleted());
        return repository.save(existing);
    }

    public void deleteTodo(Long id){
        repository.deleteById(id);
    }




}
