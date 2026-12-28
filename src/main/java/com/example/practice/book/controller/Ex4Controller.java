package com.example.practice.book.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.practice.book.service.Ex4Service;

/**
 * 练习4：删除（Controller 层）
 *
 * 要求：
 *  1. 构造器注入 Ex4Service
 *  2. @DeleteMapping("/{id}")
 *
 * 验证：
 *  DELETE http://127.0.0.1:8088/ex4/books/1   → 200
 *  DELETE http://127.0.0.1:8088/ex4/books/999 → 404
 */
@RestController
@RequestMapping("/ex4/books")
public class Ex4Controller {

    // TODO: 注入 Ex4Service

    // TODO: @DeleteMapping("/{id}") 接口
}
