package com.hujun.springdemo.security;

import com.hujun.springdemo.pojo.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class CustomUserDetails implements UserDetails {

    private final User userInfo ;

    public CustomUserDetails(User user) {
        this.userInfo = user;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
//        return userInfo.getRoleList().stream()
//                .map(SimpleGrantedAuthority::new)
//                .collect(Collectors.toList());

        return userInfo.getRoleList().stream()
                .filter(Objects::nonNull)           // 过滤 null
                .map(String::trim)                  // 去除空格
                .filter(role -> !role.isEmpty())    // 过滤空字符串
                .map(SimpleGrantedAuthority::new)   // 转为权限对象
                .collect(Collectors.toList());
    }

    @Override
    public String getPassword() {
        return userInfo.getPassword();
    }

    @Override
    public String getUsername() {
        return userInfo.getUserName();
    }
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    public Integer getUserId() {
        return userInfo.getUserId();
    }

    public List<String> getRoleList() {
        return userInfo.getRoleList();
    }

    public String getEmail() {
        return userInfo.getEmail();
    }


}
