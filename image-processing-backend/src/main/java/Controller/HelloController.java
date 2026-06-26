package com.sreeja.imageprocessing.controller;

import com.sreeja.imageprocessing.service.ImageService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private final ImageService imageService;

    public HelloController(ImageService imageService) {
        this.imageService = imageService;
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello Sreeja!";
    }

    @GetMapping("/about")
    public String about() {
        return imageService.getStatus();
    }

}
