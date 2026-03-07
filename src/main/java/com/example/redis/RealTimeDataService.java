package com.example.redis;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.redis.connection.RedisConnection;
import org.springframework.data.redis.core.RedisCallback;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;
@Service
public class RealTimeDataService {
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    // Use for high-speed counters (e.g., real-time visitor tracking)
    public void incrementCounter(String key) {
        redisTemplate.opsForValue().increment(key, 1L);
    }

    // Use Pipelining for high-volume batch writes to minimize latency
    public void batchUpdate(Map<String, String> data) {
        redisTemplate.executePipelined(new RedisCallback<Object>() {
            @Override
            public Object doInRedis(RedisConnection connection) throws DataAccessException {
                for (Map.Entry<String, String> entry : data.entrySet()) {
                    connection.set(entry.getKey().getBytes(), entry.getValue().getBytes());
                }
                return null;
            }
        });
    }

}
