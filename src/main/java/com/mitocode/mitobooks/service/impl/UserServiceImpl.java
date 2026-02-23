package com.mitocode.mitobooks.service.impl;

import com.mitocode.mitobooks.model.UserInfo;
import com.mitocode.mitobooks.repository.UserRepo;
import com.mitocode.mitobooks.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserDetailsService, UserService {

    private final UserRepo repo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserInfo user = repo.findByUsername(username);

        return User.builder()
                .username(user.getUsername())
                .password(user.getPassword())
                .roles(user.getRole())
                .build();

    }

    @Override
    public UserInfo save(UserInfo user) {
        return repo.save(user);
    }

    @Override
    public UserInfo update(Integer id, UserInfo user) {
        user.setIdUser(id);
        return repo.save(user);
    }

    @Override
    public List<UserInfo> findAll() {
        return repo.findAll();
    }

    @Override
    public UserInfo findById(Integer id) {
        return repo.findById(id).orElse(new UserInfo(0,"NO USERINFO FOUND","NOTHING","NOTHING"));
    }

    @Override
    public void delete(Integer id) {
        repo.deleteById(id);
    }
}
