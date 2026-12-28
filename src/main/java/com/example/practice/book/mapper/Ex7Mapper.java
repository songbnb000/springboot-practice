package com.example.practice.book.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 练习7：更新价格（Mapper 层）
 *
 * 要求：
 *  1. 声明方法 int updatePrice(@Param("id") long id, @Param("price") double price);
 *
 * 然后在 resources/mapper/Ex7Mapper.xml 中实现：
 *  - <update id="updatePrice"> UPDATE book SET price = #{price} WHERE id = #{id}
 */
@Mapper
public interface Ex7Mapper {
    // TODO: 声明 updatePrice 方法
}
