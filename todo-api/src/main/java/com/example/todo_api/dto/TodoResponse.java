package com.example.todo_api.dto;

public record TodoResponse(
        Long id,
        String task,
        boolean completed
) {
}
