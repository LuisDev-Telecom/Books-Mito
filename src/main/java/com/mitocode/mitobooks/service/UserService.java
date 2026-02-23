package com.mitocode.mitobooks.service;


import com.mitocode.mitobooks.model.UserInfo;

import java.util.List;

public interface UserService {
    UserInfo save(UserInfo category);
    UserInfo update(Integer id, UserInfo category);
    List<UserInfo> findAll();
    UserInfo findById(Integer id);
    void delete(Integer id);
}
