package com.example.practice.book.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.practice.book.service.Ex9Service;

/**
 * 练习9：统计总数（Controller 层）
 *
 * 要求：
 *  1. 注入 Ex9Service
 *  2. @GetMapping("/count") 返回 long
 *
 * 验证：GET http://127.0.0.1:8088/ex9/books/count
 */
@RestController
@RequestMapping("/ex9/books")
public class Ex9Controller {

    // TODO: 注入 Ex9Service

    // TODO: 统计接口
}
