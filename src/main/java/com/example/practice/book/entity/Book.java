package com.example.practice.book.entity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 图书实体（分层结构：entity 层）。
 *
 * 注意：这里用「普通类」而不是 record，方便练习 useGeneratedKeys 主键回填。
 * 字段：id、title、author、price
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
//注意： 类上使用 @Builder 可能导致没有无参构造方法
public class Book {
    private long id;
    private String title;
    private String author;
    private double price;

//    public Book() {}
//
//    public Book(long id, String title, String author, double price) {
//        this.id = id;
//        this.title = title;
//        this.author = author;
//        this.price = price;
//    }
//
//    public long getId() { return id; }
//    public void setId(long id) { this.id = id; }
//
//    public String getTitle() { return title; }
//    public void setTitle(String title) { this.title = title; }
//
//    public String getAuthor() { return author; }
//    public void setAuthor(String author) { this.author = author; }
//
//    public double getPrice() { return price; }
//    public void setPrice(double price) { this.price = price; }
}
