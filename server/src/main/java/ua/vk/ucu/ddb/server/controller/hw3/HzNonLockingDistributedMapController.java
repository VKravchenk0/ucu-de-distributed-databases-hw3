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
@RequestMapping("/counter/hazelcast/distributed-map")
public class HzNonLockingDistributedMapController {

    private final IMap<String, Long> counterMap;

    public HzNonLockingDistributedMapController(HazelcastInstance hazelcast) {
        this.counterMap = hazelcast.getMap("counter-map");
        log.info("Hazelcast client initialized");
    }

    @PostMapping
    public void increment() {
        Long counterValue = counterMap.getOrDefault("counter", 0l);
        counterMap.put("counter", counterValue + 1);
    }

    @GetMapping
    public long count() {
        return counterMap.getOrDefault("counter", 0l);
    }

    @DeleteMapping
    public void reset() throws IOException {
        counterMap.put("counter", 0L);
    }

}
