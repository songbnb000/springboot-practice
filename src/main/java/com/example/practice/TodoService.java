package com.example.practice;

import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class TodoService {
    private final List<Todo> todos = new ArrayList<>();
    private long nextId = 1;

    public synchronized List<Todo> list() {
        return List.copyOf(todos);
    }

    public synchronized Todo create(String title) {
        if (title == null || title.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Title is required");
        }
        Todo todo = new Todo(nextId++, title.strip());
        todos.add(todo);
        return todo;
    }
}
