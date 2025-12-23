package com.example.demoJWT.Controller;

import com.example.demoJWT.Dto.LoginRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {
    public String login (@RequestBody LoginRequest request){
        //Dummy
        if("Arun".equals(request.getUsername())
        && "12345".equals(request.getPassword())){
            return JwtUtil.generateToken(request.getUsername());
        }
        return "Invalid credentials";

    }
    @GetMapping("/hello")
    public String hello(@RequestBody("Authorization") String token){
        String username=JwtUtil.validateToken(token.replace("Bearer"))

    }

}
