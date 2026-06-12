package com.gp.spring_sec_demo;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("test")
    public String test(HttpServletRequest req){

        return "test message";
    }

    @GetMapping("other")
    public String other(HttpServletRequest req){

        return "other message";
    }
}
