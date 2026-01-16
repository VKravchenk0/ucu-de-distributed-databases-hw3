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
@RequestMapping("/counter/hazelcast/optimistic-lock")
public class HzOptimisticLockController {

    private static final String COUNTER_KEY = "counter";
    private final IMap<String, Long> counterMap;

    public HzOptimisticLockController(HazelcastInstance hazelcast) {
        this.counterMap = hazelcast.getMap("counter-map");
        log.info("Hazelcast client initialized");
    }

    @PostMapping
    public void increment() {
        while (true) {
            Long counterValue = counterMap.getOrDefault(COUNTER_KEY, 0l);
            if (counterMap.replace(COUNTER_KEY, counterValue, counterValue + 1)) {
                break;
            }
        }
    }

    @GetMapping
    public long count() {
        return counterMap.getOrDefault(COUNTER_KEY, 0l);
    }

    @DeleteMapping
    public void reset() throws IOException {
        counterMap.put(COUNTER_KEY, 0L);
    }

}
