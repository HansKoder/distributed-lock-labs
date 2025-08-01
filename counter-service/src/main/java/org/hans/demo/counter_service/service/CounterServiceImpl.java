package org.hans.demo.counter_service.service;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class CounterServiceImpl implements CounterService {

    private final RedisTemplate<String, String> redisTemplate;
    private final String KEY_COUNTER = "counter";

    public CounterServiceImpl(RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @Override
    public void counter()  {
        try {
            for (int i = 0; i < 100; i++) {
                Thread.sleep(100);
                increment(get());
            }

            System.out.println("Counter Redis " + get());
        } catch (InterruptedException ex) {
            System.err.println("Error " + ex.getMessage());
        }

    }

    // operations redis
    public int get() {
        String value = redisTemplate.opsForValue().get(KEY_COUNTER);
        return value == null ? 0 : Integer.parseInt(value);
    }

    public void increment(int value) {
        redisTemplate.opsForValue().set(KEY_COUNTER, String.valueOf(value + 1));
    }
}
