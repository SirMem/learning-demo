package com.smash.service.impl;

import com.smash.controller.dto.LoginDto;
import com.smash.mapper.UserMapper;
import com.smash.model.User;
import com.smash.service.UserDetailsServiceImpl;
import com.smash.service.UserService;
import com.smash.util.JwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;

    @Autowired
    public UserServiceImpl(UserMapper userMapper, PasswordEncoder passwordEncoder, JwtUtil jwtUtil, AuthenticationManager authenticationManager,  UserDetailsServiceImpl userDetailsService) {
        this.jwtUtil = jwtUtil;
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
    }


    @Override
    public ResponseEntity<?> register(LoginDto loginDto) {
        // 检查用户名是否存在
        if (userMapper.getUserByUsername(loginDto.getUsername()) != null) {
            // 返回 409 Conflict 状态码，并附带清晰的错误信息
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Username is already taken.");
        }

        User user = new User();
        user.setUsername(loginDto.getUsername());
        user.setPassword(passwordEncoder.encode(loginDto.getPassword()));
        // 分配一个默认角色，这对于后续授权至关重要
        user.setRole("ROLE_USER");

        int insert = userMapper.insert(user);
        if (insert > 0) {
            // 返回 200 OK，并附带成功的消息
            return ResponseEntity.ok("User registered successfully!");
        } else  {
            // 插入失败通常是数据库层面的问题，返回 500 更合适
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to register user due to a database error.");
        }
    }

    @Override
    public ResponseEntity<?> login(LoginDto loginDto) {

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginDto.getUsername(), loginDto.getPassword())
            );
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid username or password.");
        }

        final UserDetails userDetails = userDetailsService.loadUserByUsername(loginDto.getUsername());
        String token = jwtUtil.generateToken(userDetails.getUsername());

        return ResponseEntity.ok(token);

    }
}
