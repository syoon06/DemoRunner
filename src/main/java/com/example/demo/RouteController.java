package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RouteController {

    private Algorithm algorithm;

    @GetMapping("/check")
    public String checkRoute(@RequestParam String a, @RequestParam String b) {
        this.algorithm = new Algorithm(true, true);
        return algorithm.mainAlgorithm(a, b);
    }
}