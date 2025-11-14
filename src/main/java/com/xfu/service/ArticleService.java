package com.xfu.service;

import com.xfu.pojo.Article;
import com.xfu.pojo.PageBean;

public interface ArticleService {
    void add(Article article);

    PageBean<Article> list(Integer pageNum, Integer pageSize, Integer categoryId, String state);

    Article findById(Integer id);

    void update(Article article);

    void remove(Integer id);
}
