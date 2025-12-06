// This is the RouteController class, basically when a fetch() call is made (on index.html), it basically makes
// a call to the mainAlgorithm based on what the user entered in the text boxes. It takes those entries and converts
// them into a String array (that was really a personal choice, but it could be a regular string as well). Then,
// it uses those as the parameters (aka. the building names) and the result is handed back. We are using PostMapping
// because we need to wait for the user to put something to compare.

// For this part, I have used an LLM (ChatGPT, GPT-5) in order to understand how this works. Specifically, I learned
// that using PostMapping is most effective since my call to the algorithm is user-dependent. I have used LLM to
// initialize the tags and add import statements needed to make the call possible. Lastly, I learned that the
// "/check" acts as a breakpoint, so it runs when needed.

// By: SungJu Yoon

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