package com.example.Authentication;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class greetingControler {
    @GetMapping("/hello")
    public String greet(){
        return "hello";
    }
}
