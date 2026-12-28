package com.example.practice.book.controller;

import java.util.List;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.practice.book.entity.Book;
import com.example.practice.book.service.Ex1Service;

/**
 * 练习1：查询列表（Controller 层）
 *
 * 要求：
 *  1. 构造器注入 Ex1Service
 *  2. 添加 @GetMapping，处理 GET /ex1/books，返回图书列表
 *
 * 验证：GET http://127.0.0.1:8088/ex1/books
 */
@RestController
@RequestMapping("/ex1/books")
public class Ex1Controller {

    // TODO: 声明 Ex1Service 字段 + 构造器注入

    // TODO: @GetMapping 接口，返回 List<Book>
}
