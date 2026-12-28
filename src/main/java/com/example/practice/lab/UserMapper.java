package com.example.practice.lab;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * Lab1：UserMapper 接口（完整 CRUD）
 *
 * TODO：补全缺失的方法签名，然后在 resources/mapper/UserMapper.xml 中实现对应 SQL。
 * 参考现有的 TodoMapper 写法。
 */
@Mapper
public interface UserMapper {

    // 1. 查询全部用户
    List<User> findAll();

    // 2. 根据 id 查询单个用户（找不到返回 null）
    User findById(@Param("id") long id);

    // 3. 插入用户，并回填自增主键
    int insert(@Param("user") User user);

    // 4. 更新用户姓名
    int updateName(@Param("id") long id, @Param("name") String name);

    // 5. 根据 id 删除
    int deleteById(@Param("id") long id);

    // Lab2：动态条件查询（name 和 age 都可选）
    List<User> search(@Param("name") String name, @Param("age") Integer age);

    // Lab3：批量插入
    int batchInsert(@Param("users") List<User> users);

    // Lab4：分页查询
    List<User> findPage(@Param("offset") int offset, @Param("limit") int limit);

    // Lab4：统计总数
    long count();
}
