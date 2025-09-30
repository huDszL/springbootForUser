package com.hujun.springdemo.service;

import com.hujun.springdemo.pojo.User;
import com.hujun.springdemo.pojo.dto.UserDto;



public interface IUserService {

    /**
     *
     * @param userDto 新增的对象
     * @return
     */
    User add(UserDto userDto);

    /**
     *  编辑用户
     * @param userDto 编辑的对象
     * @return
     */
    User edit(UserDto userDto);

    /**
     * 查询用户
     * @param userId 用户的ID
     * @return
     */
    User select(Integer userId);

    /**
     * 删除用户
     *
     * @param userId
     */
    void delete(Integer userId);

    /**
     * 根据用户名获取 User
     * @param username
     * @return
     */
    User findUserByUserName(String username);
}
