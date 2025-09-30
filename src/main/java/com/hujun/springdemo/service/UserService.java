package com.hujun.springdemo.service;


import com.hujun.springdemo.exception.UserNotFoundException;
import com.hujun.springdemo.pojo.User;
import com.hujun.springdemo.pojo.dto.UserDto;
import com.hujun.springdemo.repository.UserRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service  //spring bean
public class UserService implements IUserService {

    @Autowired
    UserRepository userRepository;
    @Autowired
    PasswordEncoder passwordEncoder;

    @Override
    public User add(UserDto userDto) {
        // 调用数据类访问数据
        User user = new User();
        BeanUtils.copyProperties(userDto,user);
        if(user.getRoleList() == null || user.getRoleList().size()==0 ){
            ArrayList<String> strings = new ArrayList<>();
            strings.add("ROLE_USER");
            user.setRoleList(strings);
        }
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);
        return userRepository.save(user);  // .save 自动根据id
    }

    @Override
    public User edit(UserDto userDto) {
        User user = new User();
        BeanUtils.copyProperties(userDto,user);
        return userRepository.save(user);  // .save 自动根据id 判断是新增还是编辑
    }

    @Override
    public User select(Integer userId) {
        return userRepository.findById(userId).orElseThrow(() -> {
            throw  new UserNotFoundException("用户未找到");
        });
    }

    @Override
    public void delete(Integer userId) {
        userRepository.deleteById(userId);
    }

    @Override
    public User findUserByUserName(String username) {
        return userRepository.findUserByUserName(username).orElseThrow( ()-> {
           throw new UserNotFoundException("未找到用户："+ username) ;
        });
    }


}
