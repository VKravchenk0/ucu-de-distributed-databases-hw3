package ua.vk.ucu.ddb.server.controller.hw3;

import java.io.IOException;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hazelcast.core.HazelcastInstance;
import com.hazelcast.map.IMap;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/counter/hazelcast/pessimistic-lock")
public class HzPessimisticLockController {

    private static final String COUNTER_KEY = "counter";
    private final IMap<String, Long> counterMap;

    public HzPessimisticLockController(HazelcastInstance hazelcast) {
        this.counterMap = hazelcast.getMap("counter-map");
        log.info("Hazelcast client initialized");
    }

    @PostMapping
    public void increment() {
        counterMap.lock(COUNTER_KEY);
        try {
            Long counterValue = counterMap.getOrDefault(COUNTER_KEY, 0l);
            counterMap.put(COUNTER_KEY, counterValue + 1);
        } finally {
            counterMap.unlock(COUNTER_KEY);
        }
    }

    @GetMapping
    public long count() {
        counterMap.lock(COUNTER_KEY);
        try {
            return counterMap.getOrDefault("counter", 0l);
        } finally {
            counterMap.unlock(COUNTER_KEY);
        }
    }

    @DeleteMapping
    public void reset() throws IOException {
        counterMap.lock(COUNTER_KEY);
        try {
            counterMap.put("counter", 0L);
        } finally {
            counterMap.unlock(COUNTER_KEY);
        }
    }

}
