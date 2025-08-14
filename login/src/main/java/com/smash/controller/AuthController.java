package com.smash.controller;

import com.smash.controller.dto.LoginDto;
import com.smash.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    private UserService userService;

    @Autowired
    public void setUserService(UserService userService) {
        this.userService = userService;
    }

    @RequestMapping(value = "register", method = RequestMethod.POST)
    public ResponseEntity<?> register(@RequestParam LoginDto loginDto) {
        return userService.register(loginDto);
    }

    @RequestMapping(value = "login", method = RequestMethod.GET)
    public ResponseEntity<?> login(@RequestParam LoginDto loginDto) {
        return userService.login(loginDto);
    }

}
