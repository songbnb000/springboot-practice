package com.example.practice.book.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 练习4：删除（Mapper 层）
 *
 * 要求：
 *  1. 声明方法 int deleteById(@Param("id") long id);（返回受影响行数）
 *
 * 然后在 resources/mapper/Ex4Mapper.xml 中实现 deleteById。
 */
@Mapper
public interface Ex4Mapper {
    // TODO: 声明 deleteById 方法
}
