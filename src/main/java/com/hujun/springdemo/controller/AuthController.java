package com.hujun.springdemo.controller;


import com.hujun.springdemo.pojo.ResponseMessage;
import com.hujun.springdemo.pojo.dto.LoginRequest;
import com.hujun.springdemo.security.CustomUserDetails;
import com.hujun.springdemo.security.JwtTokenProvider;
import com.hujun.springdemo.service.UserService;
import jdk.jfr.Period;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/auth")
@Profile("!ignore")
public class AuthController {

    private static final Logger log = LoggerFactory.getLogger(AuthController.class);
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    UserService userService;

    /**
     * 登录
     * @param loginRequest
     * @return
     */
    @PostMapping("/login")
    public ResponseMessage login(@RequestBody LoginRequest loginRequest) {
        //验证用户名密码
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUserName(),
                        loginRequest.getPassword()
                )
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtTokenProvider.generateToken(authentication);

        Object principal = authentication.getPrincipal();
        Map<String, Object> userInfo = new HashMap<>();

        if (principal instanceof org.springframework.security.core.userdetails.User userDetails) {
            // 如果是 Spring Security 默认的 User 类
            userInfo.put("username", userDetails.getUsername());
//            userInfo.put("email", userDetails.getUsername()); // 如果没有 email，可以改为其他字段
            // 如果你有自定义的 UserDetails，可以获取更多字段
        } else if (principal instanceof CustomUserDetails user) {
            // 自定义UserDetails 实现类
            userInfo.put("username", user.getUsername());
            userInfo.put("email", user.getEmail());
            userInfo.put("userId", user.getUserId());
            userInfo.put("roles", user.getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority)
                    .collect(Collectors.toList()));
        }

        Map<String, Object> response = new HashMap<>();
        response.put("token", jwt);
        response.put("tokenType", "Bearer");
        response.put("userInfo", userInfo);
//        response.put("code",HttpStatus.OK.value());
//        return  ResponseEntity.ok(response);
        return ResponseMessage.success(response);
    }


}
