package com.hujun.springdemo.service;


import com.hujun.springdemo.pojo.User;
import com.hujun.springdemo.security.CustomUserDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CustomUserDetailsService  implements UserDetailsService {
    @Autowired
    private UserService userService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userService.findUserByUserName(username);

//        Collection<? extends GrantedAuthority> authorities = user.getRoleList().stream()
//                .filter(Objects::nonNull)           // 过滤 null
//                .map(String::trim)                  // 去除空格
//                .filter(role -> !role.isEmpty())    // 过滤空字符串
//                .map(SimpleGrantedAuthority::new)   // 转为权限对象
//                .collect(Collectors.toList());

        return new CustomUserDetails(user);
    }
}
