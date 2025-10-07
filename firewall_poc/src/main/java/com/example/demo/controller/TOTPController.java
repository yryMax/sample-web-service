package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.interceptor.Limiting;
import com.example.demo.interceptor.GlobalLimiting;


import lombok.extern.slf4j.Slf4j;


@Slf4j
@RestController
public class TOTPController {

    @GlobalLimiting(limitNum = 100, name = "limiting1_glb")
    @Limiting(limitNum = 10, name = "limiting1")
    @GetMapping(value = "test1/{testid}")
    public String limit1(@PathVariable("testid") Long testId) {
        return "SUCCESS1: " + String.valueOf(testId);
    }

    @GlobalLimiting(limitNum = 100, name = "limiting2_glb")
    @Limiting(limitNum = 10, name = "limiting2")
    @GetMapping(value = "test2/{testid}")
    public String limit2(@PathVariable("testid") Long testId) {
        return "SUCCESS2: " + String.valueOf(testId);
    }

}
