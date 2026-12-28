package com.example.practice.lab;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

/**
 * Lab1：UserController（完整 CRUD）
 *
 * TODO：注入 UserService，补全每个接口。
 *
 * 验证（配合 requests.http）：
 *  GET    /lab/users           → 用户列表
 *  GET    /lab/users/1         → 单个用户（不存在返回 404）
 *  POST   /lab/users           请求体 {"name":"Tom","age":18,"email":"tom@x.com"}
 *  PUT    /lab/users/1/name    请求体 {"name":"Tom2"}
 *  DELETE /lab/users/1
 */
@RestController
@RequestMapping("/lab/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<User> list() {
        return userService.list();
    }

    @GetMapping("/{id}")
    public User get(@PathVariable long id) {
        User user = userService.get(id);
        if (user == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }
        return user;
    }

    @PostMapping
    public User create(@RequestBody User user) {
        return userService.create(user);
    }

    @PutMapping("/{id}/name")
    public void updateName(@PathVariable long id, @RequestBody NameRequest request) {
        userService.updateName(id, request.name());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable long id) {
        userService.delete(id);
    }

    public record NameRequest(String name) {}
}
