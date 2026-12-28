package com.example.practice.exercises;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

/**
 * 练习6：AOP 切面（方法日志）
 *
 * 目标：用 @Aspect 在不侵入业务代码的前提下，为 Service 方法打印日志。
 *
 * TODO：
 *  1. 给 @Aspect 类 LoggingAspect 添加 @Component 和 @Aspect 注解。
 *  2. 定义一个 @Around 切点，拦截 com.example.practice.exercises.WorkService
 *     的所有方法，在方法执行前后打印日志。
 *  3. 补全 WorkService.doWork 返回 "work done"。
 *
 * 验证：GET /ex6/work → 返回 "work done"，同时在控制台看到切面打印的日志。
 */
@RestController
@RequestMapping("/ex6")
class Ex6Controller {
    private final WorkService workService;

    public Ex6Controller(WorkService workService) {
        this.workService = workService;
    }

    @GetMapping("/work")
    public String work() {
        return workService.doWork();
    }
}

@Service
class WorkService {
    public String doWork() {
        // TODO: 返回 "work done"
        return "";
    }
}

// TODO: 添加 @Aspect + @Component 注解，实现 @Around 日志切面
class LoggingAspect {
    // TODO: 使用 org.aspectj.lang.annotation.Around 拦截 WorkService 方法并打印日志
}
