package com.example.practice.exercises;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

/**
 * 练习3：@Service 业务逻辑 + 简单算法
 *
 * 目标：把业务逻辑从 Controller 抽到 Service 中。
 *
 * TODO：补全 CalculatorService 的 factorial 方法（计算阶乘）。
 *   - n < 0 抛 IllegalArgumentException
 *   - n == 0 或 1 返回 1
 *   - 用循环或递归实现
 *
 * 验证：GET /ex3/factorial/5 → "5! = 120"
 */
@RestController
@RequestMapping("/ex3")
class Ex3CalculatorController {
    private final CalculatorService service;

    public Ex3CalculatorController(CalculatorService service) {
        this.service = service;
    }

    @GetMapping("/factorial/{n}")
    public String factorial(@PathVariable int n) {
        return n + "! = " + service.factorial(n);
    }
}

@Service
class CalculatorService {
    public long factorial(int n) {
        // TODO: 实现阶乘，负数抛 IllegalArgumentException
        return 0;
    }
}
