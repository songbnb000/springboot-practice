package com.example.practice.book.service;

import org.springframework.stereotype.Service;
import com.example.practice.book.entity.Book;
import com.example.practice.book.mapper.Ex3Mapper;

/**
 * 练习3：新增 + 主键回填（Service 层）
 *
 * 要求：
 *  1. 构造器注入 Ex3Mapper
 *  2. create() 上加 @Transactional
 *  3. 校验 title 非空（null 或 isBlank → 抛 ResponseStatusException(BAD_REQUEST, "Title is required")）
 *  4. 调用 mapper.insert(book) 后，返回 book（此时 id 已被回填）
 */
@Service
public class Ex3Service {

    // TODO: 注入 Ex3Mapper

    // TODO: 实现 create(Book book) 方法（校验 + 插入 + 返回）
}
