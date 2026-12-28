package com.example.practice.book.mapper;

import org.apache.ibatis.annotations.Mapper;

/**
 * 练习9：统计总数（Mapper 层）
 *
 * 要求：
 *  1. 声明方法 long count();
 *
 * 然后在 resources/mapper/Ex9Mapper.xml 中实现：
 *  - <select id="count" resultType="long">SELECT COUNT(*) FROM book</select>
 *
 * 思考：为什么这里不需要 resultMap？（因为返回的是标量，不是对象）
 */
@Mapper
public interface Ex9Mapper {
    // TODO: 声明 count 方法
}
