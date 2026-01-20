package com.demo.child1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Child1Controller {

    @GetMapping("/child1/hello")
    public String hello() {
        return "Hello from Child Service 1";
    }
}
