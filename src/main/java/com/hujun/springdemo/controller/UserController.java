package com.hujun.springdemo.controller;


import com.hujun.springdemo.pojo.ResponseMessage;
import com.hujun.springdemo.pojo.User;
import com.hujun.springdemo.pojo.dto.UserDto;
import com.hujun.springdemo.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // 接口方法返回对象  转换为json 文本
@RequestMapping("/user")  // 添加自定义路径
public class UserController {

    /**
     * 以前的action
     */
    @Autowired
    IUserService userService;
    // 增加
    @PostMapping    // url  localhost:8080/user  method post
    public ResponseMessage<User> addUser( @Validated @RequestBody UserDto userDto) {
        User adduser = userService.add(userDto);
        return ResponseMessage.success(adduser);
    }

    // 编辑
    @PutMapping
    public ResponseMessage<User> updateUser(@Validated @RequestBody UserDto userDto) {
        User adduser = userService.edit(userDto);
        return ResponseMessage.success(adduser);
    }

    // 更新
    @GetMapping("/{userId}")
    public ResponseMessage<User> getUser(@PathVariable("userId") Integer userId) {
        User adduser = userService.select(userId);
        return ResponseMessage.success(adduser);
    }

    // 删除
    @DeleteMapping("/{userId}")
    public ResponseMessage<User> deleteUser(@PathVariable Integer userId) {
        userService.delete(userId);
        return ResponseMessage.success();
    }

}
