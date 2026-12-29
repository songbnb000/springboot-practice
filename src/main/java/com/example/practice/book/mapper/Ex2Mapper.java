package com.example.practice.book.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.example.practice.book.entity.Book;

/**
 * 练习2：按 id 查询（Mapper 层）
 *
 * 要求：
 *  1. 声明方法 Book findById(@Param("id") long id);（找不到返回 null）
 *
 * 然后在 resources/mapper/Ex2Mapper.xml 中实现：
 *  - resultMap + <select id="findById"> WHERE id = #{id}
 */
@Mapper
public interface Ex2Mapper {
    // TODO: 声明 findById 方法
    public Book findById(@Param("id") Long id);
}
