package com.example.practice.lab;

import java.util.List;
import org.springframework.web.bind.annotation.*;

/**
 * Lab2：动态条件查询
 *
 * 目标：练习 mapper 动态 SQL（<if> + <where>）以及可选参数接收。
 *
 * TODO：
 *  1. 在 UserMapper.xml 实现 search 的动态 SQL。
 *  2. 在 UserMapper 的 search 方法（已提供）。
 *  3. 补全本 Controller 的 search 接口，name 和 age 都是可选参数。
 *
 * 验证：
 *  GET /lab/users/search?name=T       → name 含 T 的用户
 *  GET /lab/users/search?age=18       → age=18 的用户
 *  GET /lab/users/search?name=T&age=18 → 同时满足
 *  GET /lab/users/search              → 全部用户
 */
@RestController
@RequestMapping("/lab/users/search")
public class UserSearchController {

    private final UserMapper userMapper;

    public UserSearchController(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @GetMapping
    public List<User> search(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Integer age) {
        return userMapper.search(name, age);
    }
}
