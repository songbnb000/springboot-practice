package com.example.practice.book.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.practice.book.entity.Book;
import com.example.practice.book.service.Ex3Service;

/**
 * 练习3：新增 + 主键回填（Controller 层）
 *
 * 要求：
 *  1. 构造器注入 Ex3Service
 *  2. @PostMapping + @RequestBody 接收 Book JSON
 *  3. 返回创建后的 Book（观察返回的 JSON 里 id 是否是数据库生成的真实值）
 *
 * 验证：POST http://127.0.0.1:8088/ex3/books
 *       请求体 {"title":"Java","author":"Tom","price":59.9}
 */
@RestController
@RequestMapping("/ex3/books")
public class Ex3Controller {

    // TODO: 注入 Ex3Service

    // TODO: @PostMapping 接口（返回 Book）
}
