package com.example.practice.book.service;

import org.springframework.stereotype.Service;
import com.example.practice.book.mapper.Ex2Mapper;
import com.example.practice.book.mapper.Ex4Mapper;

/**
 * 练习4：删除（Service 层）
 *
 * 要求：
 *  1. 注入 Ex4Mapper（删除用）和 Ex2Mapper（查询用，判断是否存在）
 *  2. delete() 上加 @Transactional
 *  3. 先 findById 判断是否存在，不存在抛 404；存在才删除
 *
 * 思考：为什么要先查再删？直接删会有什么用户体验问题？
 */
@Service
public class Ex4Service {

    // TODO: 注入 Ex4Mapper + Ex2Mapper

    // TODO: 实现 delete(long id)（存在性校验 + 删除）
}
