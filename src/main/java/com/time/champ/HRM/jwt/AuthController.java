package com.time.champ.HRM.jwt;

import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private jwtUtil jwtUtil;

    @PostMapping("/login")
    public String login(@RequestBody User user) {
        // Validate user (DB check)
        if(user.getUsername().equals("admin") && user.getPassword().equals("1234")) {
            return jwtUtil.generateToken(user.getUsername());
        }
        throw new RuntimeException("Invalid Credentials");
    }

}
