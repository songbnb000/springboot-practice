package com.example.practice.exercises;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

/**
 * 练习5：@ConfigurationProperties 读取配置
 *
 * 目标：把 application.properties 里的自定义配置绑定到 Java 对象。
 *
 * TODO：
 *  1. 在 application.properties 中添加：
 *       app.greeting.message=你好
 *       app.greeting.language=zh
 *  2. 给 AppConfig 类添加 @Component 和 @ConfigurationProperties(prefix = "app.greeting")，
 *     并声明对应字段 + getter/setter。
 *  3. 在 Controller 中注入 AppConfig 并返回 message。
 *
 * 验证：GET /ex5/greet → "你好"
 */
@RestController
@RequestMapping("/ex5")
class Ex5Controller {
    // TODO: 注入 AppConfig

    @GetMapping("/greet")
    public String greet() {
        // TODO: 返回 config 的 message
        return "";
    }
}

// TODO: 添加 @Component 和 @ConfigurationProperties(prefix = "app.greeting")
class AppConfig {
    // TODO: 字段 message、language + getter/setter
}
