package com.example.practice.book.controller;

import java.util.List;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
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
    private final Ex1Service ex1Service;

    public Ex1Controller(Ex1Service ex1Service){
        this.ex1Service = ex1Service;
    };
    // TODO: @GetMapping 接口，返回 List<Book>
    @GetMapping
    public List<Book> getList(@RequestParam(defaultValue = "1") int page, @RequestParam(defaultValue = "20") int size){
        return ex1Service.getList(page, size);
    };
}
