# springboot-practice
练习的java项目

## Spring Boot 待办练习

用 IDEA 打开本目录，选择 JDK 21，等待 Maven 导入后运行 PracticeApplication。
也可以在 PowerShell 中执行以下命令。

    cd E:\springboot-practice
    mvn spring-boot:run

打开 http://127.0.0.1:8088/?name=Java ，修改 name 看返回值。按 Ctrl+C 停止命令行服务。

## 第一次练习

打开 requests.http 依次运行请求，或者另开 PowerShell 执行以下两行。

    Invoke-RestMethod http://127.0.0.1:8088/todos -Method Post -ContentType application/json -Body '{"title":"Learn Java"}'
    Invoke-RestMethod http://127.0.0.1:8088/todos

在 TodoController.create 和 TodoService.create 分别打断点，用 Debug 启动后再发 POST 请求，观察 JSON 怎样变成 Java 对象、分配编号并保存。数据只存在内存中，重启清空。

## 后续挑战

1. 在 TodoController 增加 GET /todos/{id}，使用 @PathVariable 获取编号，查不到返回 404。
2. 给 Todo 增加 completed 字段，新增时默认 false，再用 PUT 更新完成状态。
3. 实现 DELETE /todos/{id}，删除后再次查询应返回 404。

参考 PracticeTest 为每个功能补充测试。在项目目录运行 mvn test 验证。
