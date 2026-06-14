package com.bobocode.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * Welcome controller that consists of one method that handles get request to "/welcome" and respond with a message.
 * <p>
 * The class is a Spring {@link org.springframework.stereotype.Controller @Controller}. The {@link #welcome()} method
 * is mapped to HTTP GET {@code /welcome} and is marked {@link org.springframework.web.bind.annotation.ResponseBody}
 * so the return value is written to the response body instead of resolving a view name.
 */
@Controller
public class WelcomeController {

    @GetMapping("/welcome")
    @ResponseBody
    public String welcome() {
        return "Welcome to Spring MVC!";
    }
}
