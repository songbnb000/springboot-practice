package com.example.practice.lab;

import java.util.List;
import org.springframework.web.bind.annotation.*;

/**
 * Lab4：分页查询
 *
 * 目标：练习分页（LIMIT/OFFSET）以及把分页结果封装成一个结构返回。
 *
 * TODO：
 *  1. 在 UserMapper.xml 实现 findPage 和 count。
 *  2. 补全本 Controller，返回 PageResult（数据 + 总数 + 当前页 + 每页条数）。
 *
 * 验证：
 *  GET /lab/users/page?page=1&size=2  → 第 1 页，每页 2 条
 *  GET /lab/users/page?page=2&size=2  → 第 2 页
 */
@RestController
@RequestMapping("/lab/users/page")
public class UserPageController {

    private final UserMapper userMapper;

    public UserPageController(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @GetMapping
    public PageResult page(@RequestParam(defaultValue = "1") int page,
                           @RequestParam(defaultValue = "10") int size) {
        int offset = (page - 1) * size;
        List<User> data = userMapper.findPage(offset, size);
        long total = userMapper.count();
        return new PageResult(data, total, page, size);
    }

    public record PageResult(List<User> data, long total, int page, int size) {}
}
