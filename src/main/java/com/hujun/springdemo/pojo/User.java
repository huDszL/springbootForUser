package com.hujun.springdemo.pojo;


import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Table(name = "tb_user",uniqueConstraints = {
        @UniqueConstraint(columnNames = "user_name")
})
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // 自增方式
    private Integer userId;

    @Column(name = "user_name" ,unique = true)
    private String userName;

    @Column(name = "pass_word")
    private String password;

    @Column(name = "email")
    private String email;

    @ElementCollection(fetch = FetchType.EAGER) //
    @Column(name="role")
    @CollectionTable(name="user_roles",joinColumns = @JoinColumn(name="userId"))
    private List<String> roleList = new ArrayList<>();

    public Integer getUserId() {
        return userId;
    }
    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<String> getRoleList() {
        return roleList;
    }

    public void setRoleList(List<String> roleList) {
        this.roleList = roleList;
    }
    public void addRole(String role) {
        if (!this.roleList.contains(role)) {
            this.roleList.add(role);
        }
    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", userName='" + userName + '\'' +
                ", password='" + password + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
