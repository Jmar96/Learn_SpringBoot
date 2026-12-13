package com.example.todo_api.service;

import com.example.todo_api.dto.TodoRequest;
import com.example.todo_api.dto.TodoResponse;
import com.example.todo_api.exception.ResourceNotFoundException;
import com.example.todo_api.model.AppUser;
import com.example.todo_api.model.Todo;
import com.example.todo_api.repository.AppUserRepository;
import com.example.todo_api.repository.TodoRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class) // I-enable ang Mockito sa JUnit 5
class TodoServiceTest {

    @Mock
    private TodoRepository repository; //fake database repo

    @Mock
    private AppUserRepository userRepository;

    @InjectMocks
    private TodoService service; // real service na ite-test natin (ipasok ang mock repo dito)

    @BeforeEach
    void setUpSecurityContext() {
        var auth = new UsernamePasswordAuthenticationToken("juan", null, Collections.emptyList());
        SecurityContextHolder.getContext().setAuthentication(auth);
    }

    @AfterEach
    void clearSecurityContext() {
        SecurityContextHolder.clearContext();
    }

    @Test
    void createTodo_ShouldReturnSavedTodo_WhenValidRequest() {
        AppUser juan = new AppUser();
        juan.setId(1L);
        juan.setUsername("juan");

        // 1. ARRANGE (Ihanda ang input at ang fake na sagot ng database)
        TodoRequest request = new TodoRequest("Mag-aral ng JUnit", false);

        Todo savedEntity = new Todo();
        savedEntity.setId(1L);
        savedEntity.setTask("Mag-aral ng JUnit");
        savedEntity.setCompleted(false);
        savedEntity.setUser(juan);

        when(userRepository.findByUsername("juan")).thenReturn(Optional.of(juan));
        when(repository.save(any(Todo.class))).thenReturn(savedEntity);

        // 2. ACT (patakbuhin ang real method sa TodoService)
        TodoResponse response = service.createTodo(request);

        // 3. ASSERT (I-verify kung tama ang lumabas)
        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals("Mag-aral ng JUnit", response.task());
        assertFalse(response.completed());

        //Make sure na tinawag nang 1 beses ang repository.save()
        verify(repository, times(1)).save(any(Todo.class));
    }

    @Test
    void createTodo_ShouldThrowException_WhenTaskIsBlank() {
        // 1. ARRANGE
        TodoRequest blankRequest = new TodoRequest("   ", false);

        // 2. ACT & 3. ASSERT (I-check kung mag-throw ng IllegalArgumentException)
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> service.createTodo(blankRequest)
        );

        assertEquals("Hindi pwedeng blangko ang task!", exception.getMessage());
        // Siguraduhing HINDI nag-save sa database dahil nag-error agad
        verify(repository, never()).save(any());
    }

    @Test
    void updateTodo_ShouldThrowNotFound_WhenIdDoesNotExistForUser() {
        // 1. ARRANGE (Kunwari walang ID 99 sa database)
        when(repository.findByIdAndUserUsername(99L, "juan")).thenReturn(Optional.empty());
        TodoRequest updateRequest = new TodoRequest("Updated task", true);

        // 2. ACT & 3. ASSERT
        assertThrows(
                ResourceNotFoundException.class,
                () -> service.updateTodo(99L, updateRequest)
        );
    }
}
