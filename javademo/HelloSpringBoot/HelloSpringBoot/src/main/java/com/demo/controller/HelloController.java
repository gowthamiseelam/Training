package com.demo.controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {
    @GetMapping("/hello/")
    //@RequestMapping(value="/hello",method= RequestMethod.GET)
    public  String sayHello() {
        return "Hello, Welcome to Spring Boot Application!";
    }

    @GetMapping("/greet")
    public String greet() {
        return "Greetings from HelloController!";
    }

    @GetMapping("/mytest/{pid}")
    public String mytest(@PathVariable int pid) {
        return "Hello from "+pid;
    }

    @GetMapping("/greett/{pid}/name/{pname}")
    public String greett(@PathVariable int pid, @PathVariable String pname) {
        return "Hello from " + pid + " Name: " + pname;
    }
}
