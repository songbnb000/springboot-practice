package com.example.practice.book.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 练习8：批量删除（Mapper 层）
 *
 * 要求：
 *  1. 声明方法 int batchDelete(@Param("ids") List<Long> ids);
 *
 * 然后在 resources/mapper/Ex8Mapper.xml 中实现：
 *  - DELETE FROM book WHERE id IN
 *  - <foreach collection="ids" item="id" open="(" separator="," close=")">#{id}</foreach>
 */
@Mapper
public interface Ex8Mapper {
    // TODO: 声明 batchDelete 方法
}
