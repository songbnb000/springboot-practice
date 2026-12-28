package com.example.practice.book.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.practice.book.service.Ex7Service;

/**
 * 练习7：更新价格（Controller 层）
 *
 * 要求：
 *  1. 注入 Ex7Service
 *  2. @PutMapping("/{id}/price")，@PathVariable 接收 id
 *  3. 请求体用 record PriceRequest(double price) 承载
 *
 * 验证：
 *  PUT http://127.0.0.1:8088/ex7/books/1/price  请求体 {"price":88.8}
 *  PUT http://127.0.0.1:8088/ex7/books/999/price → 404
 */
@RestController
@RequestMapping("/ex7/books")
public class Ex7Controller {

    // TODO: 注入 Ex7Service

    // TODO: 更新接口（@PutMapping + @RequestBody PriceRequest）

    // TODO: 定义 record PriceRequest(double price)
}
