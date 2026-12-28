package com.example.practice.book.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import com.example.practice.book.entity.Book;

/**
 * 练习1：查询列表（Mapper 层）
 *
 * 要求：
 *  1. 声明方法 List<Book> findAll();
 *
 * 然后在 resources/mapper/Ex1Mapper.xml 中实现：
 *  - resultMap 映射（id、title、author、price）
 *  - <select id="findAll"> 按 id 排序返回全部图书
 */
@Mapper
public interface Ex1Mapper {
    // TODO: 声明 findAll 方法
    List<Book> findAll();
}
