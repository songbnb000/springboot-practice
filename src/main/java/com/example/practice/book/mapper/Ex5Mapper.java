package com.example.practice.book.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.example.practice.book.entity.Book;

/**
 * 练习5：分页查询（Mapper 层）
 *
 * 要求：
 *  1. List<Book> findPage(@Param("offset") int offset, @Param("limit") int limit);
 *  2. long count();
 *
 * 然后在 resources/mapper/Ex5Mapper.xml 中实现：
 *  - findPage：SELECT ... ORDER BY id LIMIT #{limit} OFFSET #{offset}
 *  - count：SELECT COUNT(*) FROM book（注意 resultType="long"）
 */
@Mapper
public interface Ex5Mapper {
    // TODO: 声明 findPage 方法

    // TODO: 声明 count 方法
}
