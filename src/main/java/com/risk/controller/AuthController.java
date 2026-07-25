package com.risk.controller;

import com.risk.dto.LoginRequestDto;
import org.springframework.web.bind.annotation.*;

@RestController()
@RequestMapping("/api/auth")
public class AuthController {
    @PostMapping("/login")
    public String login(@RequestParam String username){
        System.out.println(username);
        return  "Hello" + username;
    }

}
