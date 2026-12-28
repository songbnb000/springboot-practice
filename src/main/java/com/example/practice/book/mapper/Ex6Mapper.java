package com.example.practice.book.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.example.practice.book.entity.Book;

/**
 * 练习6：动态条件查询（Mapper 层）
 *
 * 要求：
 *  1. 声明方法：
 *     List<Book> search(@Param("title") String title,
 *                       @Param("author") String author,
 *                       @Param("minPrice") Double minPrice,
 *                       @Param("maxPrice") Double maxPrice);
 *
 * 然后在 resources/mapper/Ex6Mapper.xml 中实现动态 SQL：
 *  - 用 <where> 包裹所有条件
 *  - title 非空 → title LIKE CONCAT('%', #{title}, '%')
 *  - author 非空 → author = #{author}
 *  - minPrice 非 null → price >= #{minPrice}（XML 里 > 要写成 &gt;）
 *  - maxPrice 非 null → price <= #{maxPrice}（XML 里 < 要写成 &lt;）
 *
 * 思考：<where> 会自动去掉开头多余的 AND/OR，所以只有第一个条件不用写 AND
 */
@Mapper
public interface Ex6Mapper {
    // TODO: 声明 search 方法
}
