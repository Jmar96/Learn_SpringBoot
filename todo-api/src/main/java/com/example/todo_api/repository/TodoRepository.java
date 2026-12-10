package com.example.todo_api.repository;

import com.example.todo_api.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TodoRepository extends JpaRepository<Todo, Long> {
    List<Todo> id(Long id);

    List<Todo> id(Long id);
}
