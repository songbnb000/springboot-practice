package com.example.practice.book.controller;

import com.example.practice.book.entity.Book;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.practice.book.service.Ex2Service;

/**
 * 练习2：按 id 查询（Controller 层）
 *
 * 要求：
 *  1. 构造器注入 Ex2Service
 *  2. @GetMapping("/{id}")，用 @PathVariable 接收 id
 *  3. 查不到时抛 ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found")
 *
 * 验证：
 *  GET http://127.0.0.1:8088/ex2/books/1   → 200 返回图书
 *  GET http://127.0.0.1:8088/ex2/books/999 → 404
 */
@RestController
@RequestMapping("/ex2/books")
public class Ex2Controller {

    private final Ex2Service ex2Service;
    // TODO: 注入 Ex2Service
    public  Ex2Controller (Ex2Service ex2Service){
        this.ex2Service = ex2Service;
    }
    @GetMapping("/{id}")
    public ResponseEntity<Book> findById(@PathVariable("id") Long id){
        Book book = ex2Service.findById(id);
        if(book == null){
            //返回404
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(book);
    };
    // TODO: @GetMapping("/{id}") 接口（记得处理 404）
}
