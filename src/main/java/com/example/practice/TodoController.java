package com.example.practice;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class TodoController {
    private final TodoService service;

    public TodoController(TodoService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String hello(@RequestParam(defaultValue = "Spring Boot") String name) {
        return "Hello, " + name + "!";
    }

    @GetMapping("/todos")
    public List<Todo> list() {
        return service.list();
    }

    @PostMapping("/todos")
    public Todo create(@RequestBody CreateTodo request) {
        return service.create(request.title());
    }

    public record CreateTodo(String title) {}
}
