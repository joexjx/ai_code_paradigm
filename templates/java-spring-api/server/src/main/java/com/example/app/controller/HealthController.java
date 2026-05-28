package com.example.app.controller;

import com.example.app.common.Result;
import java.util.Collections;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {
    @GetMapping("/health")
    public Result<Map<String, String>> health() {
        return Result.success(Collections.singletonMap("status", "UP"));
    }
}
