package com.glowup.revengeapi;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
public class RevengeapiApplicationController {
    @RequestMapping("/")
    public String home() {
        return "Welcome to the Revenge API!";
    }
}
