package org.hans.demo.counter_service.service;

import org.apache.curator.framework.CuratorFramework;
import org.apache.curator.framework.recipes.locks.InterProcessMutex;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class CounterServiceImpl implements CounterService {

    private final RedisTemplate<String, String> redisTemplate;
    private final String KEY_COUNTER = "counter";
    private final CuratorFramework curatorFramework;

    public CounterServiceImpl(
            RedisTemplate<String, String> redisTemplate,
            CuratorFramework curatorFramework) {
        this.redisTemplate = redisTemplate;
        this.curatorFramework = curatorFramework;
    }

    @Override
    public void counter()  {
        InterProcessMutex lock = new InterProcessMutex(curatorFramework, "/counter-lock");
        try {
            if (lock.acquire(20, TimeUnit.SECONDS)) {
                for (int i = 0; i < 100; i++) {
                    Thread.sleep(100);
                    increment(get());
                }

                System.out.println("Counter Redis " + get());
            }

        } catch (Exception ex) {
            System.err.println("Error " + ex.getMessage());
        } finally {
            try {
                lock.release();
            } catch (Exception ignored) {}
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
