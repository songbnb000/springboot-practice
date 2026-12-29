package com.example.practice.book.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.practice.book.entity.Book;
import com.example.practice.book.mapper.Ex1Mapper;

/**
 * 练习1：查询列表（Service 层）
 *
 * 要求：
 *  1. 构造器注入 Ex1Mapper（字段用 private final）
 *  2. 实现 list() 方法，委托 mapper 返回列表
 */
@Service
public class Ex1Service {

    // TODO: 声明 Ex1Mapper 字段 + 构造器注入
    private final Ex1Mapper ex1Mapper;

    public Ex1Service(Ex1Mapper ex1Mapper){
        this.ex1Mapper = ex1Mapper;
    }
    public List<Book> getList(int page, int size) {
        int offset = (page - 1) * size;
        // TODO: 委托 mapper
        return ex1Mapper.findAll(offset, size);
    }
}
