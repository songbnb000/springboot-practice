package com.example.practice.book.service;

import org.springframework.stereotype.Service;
import com.example.practice.book.mapper.Ex7Mapper;

/**
 * 练习7：更新价格（Service 层）
 *
 * 要求：
 *  1. 注入 Ex7Mapper
 *  2. updatePrice() 上加 @Transactional
 *  3. 调用 mapper 后判断返回的行数：rows == 0 说明 id 不存在 → 抛 404
 *
 * 思考：更新接口如何知道「更新了 0 行」意味着什么？
 */
@Service
public class Ex7Service {

    // TODO: 注入 Ex7Mapper

    // TODO: 实现 updatePrice（@Transactional + 行数判断抛 404）
}
