package com.example.springlesson;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello,Spring Boot!";
        
    }
    
    @GetMapping("/me")
    public String me() {
        return "八重樫若葉です。SpringBootの学習を始めます";
    }
}
