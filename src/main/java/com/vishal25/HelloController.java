package com.vishal25;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello Jenkins!";
    }

    @GetMapping("/health")
    public String health() {
        return "Application is running";
    }

    @GetMapping("/user")
    public Map<String,String> getUser() {
        Map<String,String> map=new HashMap<>();
        map.put("name","vishal");
        map.put("age","23");
        map.put("study","btech");
        map.put("clg","nitkkr");

        return map;
    }

    @GetMapping("/hellojenkins")
    public String hellojenkins() {
        return "Hello Jenkins Pipeline!";
    }

    @GetMapping("/hellopr")
    public String hellopr() {
        return "Testing PR-based Jenkins pipeline bla bla bla hello world";
    }

    @GetMapping("/change001")
    public String change001() {
        return "change001";
    }

    @GetMapping("/change002")
    public String change002() {
        return "123";
    }
}