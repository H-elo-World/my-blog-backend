package com.xfu.service;

import com.xfu.pojo.User;

public interface UserService {
    //根据用户名查询用户
    User findUserName(String username);

    //注册
    void register(String username, String password);

    //更新
    void update(User user);

    //更新头像
    void updateAvatar(String avatarUrl);

    //更改密码
    void updatePwd(String newPwd);
}
