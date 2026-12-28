package com.example.practice.book.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.practice.book.service.Ex5Service;

/**
 * 练习5：分页查询（Controller 层）
 *
 * 要求：
 *  1. 注入 Ex5Service
 *  2. @GetMapping，参数用 @RequestParam：
 *     - page：defaultValue = "1"
 *     - size：defaultValue = "10"
 *  3. 返回 Ex5Service.PageResult
 *
 * 验证：
 *  GET http://127.0.0.1:8088/ex5/books/page?page=1&size=2
 *  GET http://127.0.0.1:8088/ex5/books/page?page=2&size=2
 */
@RestController
@RequestMapping("/ex5/books/page")
public class Ex5Controller {

    // TODO: 注入 Ex5Service

    // TODO: 分页接口（接收 page、size，带默认值）
}
