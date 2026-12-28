package com.example.practice.lab;

/**
 * Lab1~Lab4 共用的用户实体。
 *
 * 注意：这里故意用「普通类」而不是 record，方便练习 useGeneratedKeys 主键回填。
 * 字段：id、name、age、email
 */
public class User {
    private long id;
    private String name;
    private int age;
    private String email;

    public User() {}

    public User(long id, String name, int age, String email) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.email = email;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
