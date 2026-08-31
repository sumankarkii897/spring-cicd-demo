package com.example.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;

import org.springframework.web.bind.annotation.GetMapping;

@Slf4j
@RestController
@RequestMapping("/demo")
public class DemoController {

    @GetMapping("hello")
    public String getHello() {
        log.info("into getHello");
        return "Hello world!";
       
    }
    

}

