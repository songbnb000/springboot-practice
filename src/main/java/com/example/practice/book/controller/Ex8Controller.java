package com.example.practice.book.controller;

import java.util.List;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.practice.book.service.Ex8Service;

/**
 * 练习8：批量删除（Controller 层）
 *
 * 要求：
 *  1. 注入 Ex8Service
 *  2. @DeleteMapping("/batch")，用 @RequestParam List<Long> ids 接收
 *     （URL 形如 ?ids=1,2,3，Spring 会自动按逗号拆分成 List）
 *  3. 返回删除的行数
 *
 * 验证：DELETE http://127.0.0.1:8088/ex8/books/batch?ids=1,2,3
 */
@RestController
@RequestMapping("/ex8/books")
public class Ex8Controller {

    // TODO: 注入 Ex8Service

    // TODO: 批量删除接口（返回 int）
}
