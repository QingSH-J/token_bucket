package com.example.token_bucket.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.token_bucket.limiter.Limiter;

@RestController
public class TestController {
    
    @GetMapping("/data")
    @Limiter
    public String getData(){
        return "阁下成功获得数据";
    }

    @GetMapping("/info")
    public String getInfo(){
        return "阁下成功获得信息，这并不会被限流";
    }
}
