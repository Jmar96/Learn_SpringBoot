package com.example.todo_api.repository;

import com.example.todo_api.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TodoRepository extends JpaRepository<Todo, Long> {
    // Kinukuha lang ang todos na pag-aari ng specific username
    List<Todo> findAllByUserUsername(String username);

    // Hinahanap ang todo gamit ang ID AT username (para hindi ma-access ng ibang user)
    Optional<Todo> findByIdAndUserUsername(Long id, String username);
}
