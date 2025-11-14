package com.xfu.service;

import com.xfu.pojo.Category;
import com.xfu.pojo.Result;

import java.util.List;

public interface CategoryService {


    //添加
    void add(Category category);

    //查看列表
    List<Category> list();

    Category findById(Integer id);

    void update(Category category);

    void remove(Integer category);
}
