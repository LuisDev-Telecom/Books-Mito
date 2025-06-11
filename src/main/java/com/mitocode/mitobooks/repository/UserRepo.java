package com.mitocode.mitobooks.repository;

import com.mitocode.mitobooks.model.Book;
import com.mitocode.mitobooks.model.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<UserInfo,Integer> {

    //SELECT * FROM USER_INFO WHERE USERNAME= ?
    UserInfo findByUsername(String username);
}
