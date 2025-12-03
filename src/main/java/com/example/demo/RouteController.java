package com.example.demo;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RouteController {

    private Algorithm algorithm;

    @PostMapping("/check")
    public String checkRoute(@RequestBody String[] userInput) {
        String a = userInput[0];
        String b = userInput[1];

        this.algorithm = new Algorithm(true, true);
        return algorithm.mainAlgorithm(a, b);
    }
}