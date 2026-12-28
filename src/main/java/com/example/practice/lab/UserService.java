package com.example.practice.lab;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Lab1：UserService（完整 CRUD）
 *
 * TODO：注入 UserMapper，补全每个方法，把业务逻辑写在这里（Controller 只做参数转发）。
 *   - create：校验 name 不能为空，调用 mapper.insert
 *   - 其余方法直接委托 mapper
 */
@Service
public class UserService {

    private final UserMapper userMapper;

    public UserService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public List<User> list() {
        return userMapper.findAll();
    }

    public User get(long id) {
        return userMapper.findById(id);
    }

    @Transactional
    public User create(User user) {
        if (user.getName() == null || user.getName().isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }
        userMapper.insert(user);
        return user;
    }

    public void updateName(long id, String name) {
        userMapper.updateName(id, name);
    }

    public void delete(long id) {
        userMapper.deleteById(id);
    }
}
