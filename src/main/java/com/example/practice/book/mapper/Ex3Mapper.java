package com.example.practice.book.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.example.practice.book.entity.Book;

/**
 * 练习3：新增 + 主键回填（Mapper 层）
 *
 * 要求：
 *  1. 声明方法 int insert(@Param("book") Book book);
 *
 * 然后在 resources/mapper/Ex3Mapper.xml 中实现：
 *  - <insert> 需要 useGeneratedKeys="true" keyProperty="book.id" keyColumn="id"
 *  - 插入 title、author、price 三列
 *
 * 思考：插入前 book.id 是多少？插入后变成什么？（JDBC 的 getGeneratedKeys）
 */
@Mapper
public interface Ex3Mapper {
    // TODO: 声明 insert 方法
}
