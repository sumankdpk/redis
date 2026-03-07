package com.example.redis;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/redis")
public class RedisTestController {
    @Autowired
    private RealTimeDataService redisService;

    // Test simple increment: http://localhost:8080/api/redis/hit?key=page_views
    @PostMapping("/hit")
    public String increment(@RequestParam String key) {
        redisService.incrementCounter(key);
        return "Counter updated for: " + key;
    }

    // Test batch update: http://localhost:8080/api/redis/batch
    @PostMapping("/batch")
    public String testBatch() {
        Map<String, String> data = new HashMap<>();
        data.put("user:1", "Active");
        data.put("user:2", "Idle");
        redisService.batchUpdate(data);
        return "Batch update completed via Lettuce Pipelining";
    }
}
