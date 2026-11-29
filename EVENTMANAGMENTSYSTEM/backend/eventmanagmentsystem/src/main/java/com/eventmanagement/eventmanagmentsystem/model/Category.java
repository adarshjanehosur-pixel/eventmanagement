package com.eventmanagement.eventmanagmentsystem.model;

import jakarta.persistence.*;

@Entity
@Table(name="categories")
public class Category {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long categoryId;
    @Column(nullable=false, unique=true, length=100) private String categoryName;
    public Category() {}
    public Category(String name){this.categoryName=name;}
    public Long getCategoryId(){return categoryId;} public void setCategoryId(Long id){this.categoryId=id;}
    public String getCategoryName(){return categoryName;} public void setCategoryName(String v){this.categoryName=v;}
}
