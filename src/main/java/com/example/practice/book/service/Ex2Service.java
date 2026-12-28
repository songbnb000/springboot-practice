package com.example.practice.book.service;

import org.springframework.stereotype.Service;
import com.example.practice.book.entity.Book;
import com.example.practice.book.mapper.Ex2Mapper;

/**
 * 练习2：按 id 查询（Service 层）
 *
 * 要求：构造器注入 Ex2Mapper，实现 get(id) 委托 mapper
 */
@Service
public class Ex2Service {

    // TODO: 注入 Ex2Mapper

    public Book get(long id) {
        // TODO: 委托 mapper
        return null;
    }
}
