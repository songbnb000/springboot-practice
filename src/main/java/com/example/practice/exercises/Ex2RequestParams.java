package com.example.practice.exercises;

import org.springframework.web.bind.annotation.*;

/**
 * 练习2：@RestController 与请求参数接收
 *
 * 目标：练习接收不同位置的请求参数。
 *
 * TODO：补全下面四个接口方法，正确接收参数并返回字符串。
 *
 * 验证示例：
 *  GET  /ex2/path/123          → "path id: 123"
 *  GET  /ex2/query?name=Tom    → "query name: Tom"
 *  POST /ex2/body              请求体 {"name":"Jerry"} → "body name: Jerry"
 *  GET  /ex2/header            请求头 X-Token=abc → "header token: abc"
 */
@RestController
@RequestMapping("/ex2")
public class Ex2RequestParams {

    // 路径参数 @PathVariable
    @GetMapping("/path/{id}")
    public String path(@PathVariable long id) {
        // TODO: 返回 "path id: " + id
        return "path id: " + id;
    }
    // 查询参数 @RequestParam
    @GetMapping("/query")
    public String query(@RequestParam String name) {
        // TODO: 返回 "query name: " + name
        return "";
    }

    // 请求体 @RequestBody（需要一个 record 承载 JSON）
    @PostMapping("/body")
    public String body(@RequestBody BodyRequest request) {
        // TODO: 返回 "body name: " + request.name()
        return "";
    }

    // 请求头 @RequestHeader
    @GetMapping("/header")
    public String header(@RequestHeader("X-Token") String token) {
        // TODO: 返回 "header token: " + token
        return "";
    }

    public record BodyRequest(String name) {}
}
