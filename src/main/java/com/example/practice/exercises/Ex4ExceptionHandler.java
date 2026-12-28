package com.example.practice.exercises;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * 练习4：全局异常处理 @ControllerAdvice / @RestControllerAdvice
 *
 * 目标：当业务抛出异常时，统一返回友好的错误信息，而不是默认的 500。
 *
 * TODO：
 *  1. Ex4Controller.divide 里，当除数为 0 时抛出 ArithmeticException。
 *  2. 在 GlobalExceptionHandler 中用 @ExceptionHandler 捕获 ArithmeticException，
 *     返回 400 和错误信息（如 "除数不能为 0"）。
 *
 * 验证：
 *  GET /ex4/divide/10/2 → "10 / 2 = 5"
 *  GET /ex4/divide/10/0 → 400，返回 {"message":"除数不能为 0"}（或类似结构）
 */
@RestController
@RequestMapping("/ex4")
class Ex4Controller {

    @GetMapping("/divide/{a}/{b}")
    public String divide(@PathVariable int a, @PathVariable int b) {
        // TODO: 当 b == 0 时抛出 ArithmeticException("除数不能为 0")
        return a + " / " + b + " = " + (a / b);
    }
}

@RestControllerAdvice
class GlobalExceptionHandler {

    // TODO: 添加 @ExceptionHandler 方法，捕获 ArithmeticException，返回 400
}
