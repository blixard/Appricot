package com.appricot.alpha.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AppricotTestController {

    public record TestResponse(String message) {}

    @Value("${appricot.alpha.test}")
    String testValue;

    @GetMapping("/test")
    public ResponseEntity<TestResponse> test(){
        System.out.println(testValue);

        return ResponseEntity.ok().body(new TestResponse(testValue));
    }

    @PostMapping("/test")
    public ResponseEntity<TestResponse> testPost(){
        System.out.println(testValue);

        return ResponseEntity.ok().body(new TestResponse(testValue));
    }
}
