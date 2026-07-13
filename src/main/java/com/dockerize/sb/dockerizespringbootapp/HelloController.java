package com.dockerize.sb.dockerizespringbootapp;

/* author :  Ankul Deshpande */

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/docker/hello")
    public String hello() {
        return "dockerize the spring boot application";
    }
}
