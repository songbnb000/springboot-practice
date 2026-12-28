# 三层练习：mapper → service → controller

这是一套覆盖「数据访问层 → 业务逻辑层 → 表现层」三个层面的练习。
实体使用 `Book`（图书），不跟已有的 `Todo` / `User` 冲突。

## 目录结构

```
src/main/java/com/example/practice/exercises/crud/
├── Book.java            实体（普通类，便于主键回填练习）
├── Ex7BookMapper.java   Mapper 接口（TODO 待补全）
├── Ex8BookService.java  Service 业务逻辑（TODO 待补全）
└── Ex9BookController.java Controller 接口（TODO 待补全）

src/main/resources/
├── mapper/BookMapper.xml    MyBatis SQL 映射（TODO 待补全）
└── schema.sql               （已含 book 表）
```

## 练习目标

| 练习 | 层 | 要补全的内容 |
|------|----|--------------|
| Ex7 | Mapper | 接口方法签名 + XML 中的 resultMap / select / insert / delete |
| Ex8 | Service | list / get / create / delete，含校验与事务 |
| Ex9 | Controller | list / get / create / delete 四个 REST 接口 |

## 详细要求

### Ex7 — Mapper 层
1. 在 `Ex7BookMapper.java` 中补全 `findById`、`insert`、`deleteById` 三个方法签名（参数用 `@Param` 注解）。
2. 在 `BookMapper.xml` 中取消注释并补全：
   - `resultMap`：把列映射到 `Book` 的 id/title/author/price。
   - `findAll`：查询全部，按 id 排序。
   - `findById`：按 id 查询单条。
   - `insert`：`useGeneratedKeys="true"`，`keyProperty="book.id"`，实现主键回填。
   - `deleteById`：按 id 删除。
3. 注意：接口方法名必须与 XML 中的 `id` 完全一致。

### Ex8 — Service 层
1. 注入 `Ex7BookMapper`（构造器已写好）。
2. `list()`：委托 `findAll`。
3. `get(id)`：委托 `findById`，找不到返回 `null`。
4. `create(book)`：校验 `title` 非空，否则抛 `ResponseStatusException(BAD_REQUEST)`；调用 `insert` 并返回带 id 的 book。
5. `delete(id)`：先 `findById` 判断是否存在，不存在抛 `ResponseStatusException(NOT_FOUND)`，存在则删除。
6. 写操作记得保留 `@Transactional`。

### Ex9 — Controller 层
1. 注入 `Ex8BookService`（构造器已写好）。
2. `list()`：委托 `service.list()`。
3. `get(id)`：委托 `service.get(id)`，为 null 时返回 404（已实现，可参考）。
4. `create(book)`：委托 `service.create(book)`。
5. `delete(id)`：委托 `service.delete(id)`。
6. Controller 只做参数接收与转发，业务逻辑都在 Service。

## 验证

启动应用后，用 `requests.http` 中的「Ex7-9 三层练习」部分，或手动执行：

```powershell
# 创建
Invoke-RestMethod http://127.0.0.1:8088/ex9/books -Method Post -ContentType application/json -Body '{"title":"Java","author":"Tom","price":59.9}'

# 列表
Invoke-RestMethod http://127.0.0.1:8088/ex9/books

# 查询单个
Invoke-RestMethod http://127.0.0.1:8088/ex9/books/1

# 删除
Invoke-RestMethod http://127.0.0.1:8088/ex9/books/1 -Method Delete
```

## 答案提示（顺序建议）

1. 先写 Mapper 接口方法签名 → 再写 XML SQL。
2. 补 Service，注入 Mapper 并委托。
3. 最后补 Controller，只做转发。
4. 全部补完后 `mvn spring-boot:run`，用上面的请求验证主键回填是否生效（创建后返回的 book 里 id 应为自动生成的递增编号）。
