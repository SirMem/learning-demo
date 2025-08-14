package com.smash.service;

import com.smash.controller.dto.LoginDto;
import org.springframework.http.ResponseEntity;

public interface UserService {

    ResponseEntity<?> register(LoginDto loginDto);

    ResponseEntity<?> login(LoginDto loginDto);


}
