package com.example.practice.book.controller;

import java.util.List;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.practice.book.entity.Book;
import com.example.practice.book.service.Ex6Service;

/**
 * 练习6：动态条件查询（Controller 层）
 *
 * 要求：
 *  1. 注入 Ex6Service
 *  2. @GetMapping，四个参数都用 @RequestParam(required = false)：
 *     title、author、minPrice、maxPrice
 *
 * 验证：
 *  GET http://127.0.0.1:8088/ex6/books/search?title=Java
 *  GET http://127.0.0.1:8088/ex6/books/search?author=Tom
 *  GET http://127.0.0.1:8088/ex6/books/search?minPrice=10&maxPrice=50
 *  GET http://127.0.0.1:8088/ex6/books/search            → 全部
 */
@RestController
@RequestMapping("/ex6/books/search")
public class Ex6Controller {

    // TODO: 注入 Ex6Service

    // TODO: 搜索接口（四个可选参数）
}
