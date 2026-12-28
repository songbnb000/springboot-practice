package com.example.practice.lab;

import java.util.List;
import org.springframework.web.bind.annotation.*;

/**
 * Lab3：批量操作（<foreach>）
 *
 * 目标：练习 mapper 的 batchInsert 批量插入（用 <foreach>）。
 *
 * TODO：
 *  1. 在 UserMapper.xml 实现 batchInsert。
 *  2. 补全本 Controller 的批量插入接口。
 *
 * 验证：
 *  POST /lab/users/batch
 *  请求体 [{"name":"A","age":20,"email":"a@x.com"},{"name":"B","age":21,"email":"b@x.com"}]
 *  → 返回插入的数量（2）
 */
@RestController
@RequestMapping("/lab/users")
public class UserBatchController {

    private final UserMapper userMapper;

    public UserBatchController(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @PostMapping("/batch")
    public int batch(@RequestBody List<User> users) {
        return userMapper.batchInsert(users);
    }
}
