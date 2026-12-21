package com.nvno.userservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
public class PingController {

    @GetMapping("/ping")
    public PingResponse ping() {
        return new PingResponse("user-service", "UP");
    }

    public record PingResponse(String service, String status) {}
}