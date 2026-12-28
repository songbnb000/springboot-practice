package com.example.practice.exercises;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

/**
 * 练习1：依赖注入（构造器注入）
 *
 * 目标：通过构造器注入让 Engine 被 Car 使用，而不是在 Car 内部 new 出来。
 *
 * TODO：
 *  1. 给 Engine 类添加 @Component 注解，让它成为 Spring 管理的 Bean。
 *  2. 在 Car 的构造器中注入 Engine（提示：构造器注入不需要 @Autowired，
 *     但为了练习也可以加上）。
 *  3. 补全 Car.start() 方法，调用 engine.run() 并返回结果。
 *
 * 验证：启动应用后，访问 GET /ex1/drive 应返回 "Engine running! Car is driving!"
 */

@Component
class Engine {
    public String run() {
        return "Engine running!";
    }
}

@Service
class Car {
    // TODO: 声明一个 Engine 类型的字段，并通过构造器注入
    private final Engine engine;
    // TODO: 补全构造器，接收并保存 Engine
    public Car(Engine engine) {
        this.engine = engine;
    }

    public String start() {
        // TODO: 返回 engine.run() + " Car is driving!"
        engine.run();
        return "";
    }
}
