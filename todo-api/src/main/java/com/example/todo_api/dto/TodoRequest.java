package com.example.todo_api.dto;

public record TodoRequest(
        String task,
        boolean completed
) {

}
