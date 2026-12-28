package com.example.practice.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.example.practice.Todo;

@Mapper
public interface TodoMapper {

    List<Todo> findAll();

    Todo findById(@Param("id") long id);

    int insert(@Param("todo") Todo todo);

    int deleteById(@Param("id") long id);
}
