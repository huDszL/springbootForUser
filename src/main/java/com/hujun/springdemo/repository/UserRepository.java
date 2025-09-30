package com.hujun.springdemo.repository;


import com.hujun.springdemo.pojo.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 第一参数操作的类， 第二个参数 主键id的类型
 * CrudRepository
 * yiqiand  DAO
 */
@Repository
public interface UserRepository extends CrudRepository<User,Integer> {
    List<User> getUserByUserName(String userName);
    Optional<User> findUserByUserName(String username);
}
