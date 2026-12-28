package com.example.practice.book.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.practice.book.entity.Book;
import com.example.practice.book.mapper.Ex5Mapper;

/**
 * 练习5：分页查询（Service 层）
 *
 * 要求：
 *  1. 注入 Ex5Mapper
 *  2. page(int page, int size)：
 *     - 校验 page >= 1、size >= 1，否则抛 IllegalArgumentException
 *     - offset = (page - 1) * size
 *     - 调 findPage(offset, size) 拿数据，调 count() 拿总数
 *     - 返回 PageResult(data, total, page, size)
 *  3. 定义 record PageResult(List<Book> data, long total, int page, int size)
 *
 * 思考：为什么第 1 页的 offset 是 0？page=2、size=2 时 offset 是多少？
 */
@Service
public class Ex5Service {

    // TODO: 注入 Ex5Mapper

    // TODO: 实现 page 方法 + 定义 PageResult record
}
