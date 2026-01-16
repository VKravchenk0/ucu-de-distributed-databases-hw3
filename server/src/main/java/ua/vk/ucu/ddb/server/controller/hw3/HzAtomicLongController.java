package ua.vk.ucu.ddb.server.controller.hw3;

import java.io.IOException;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hazelcast.core.HazelcastInstance;
import com.hazelcast.cp.IAtomicLong;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/counter/hazelcast/atomic-long")
public class HzAtomicLongController {

    private final IAtomicLong counter;

    public HzAtomicLongController(HazelcastInstance hazelcast) {
        counter = hazelcast.getCPSubsystem().getAtomicLong( "counter" );
        log.info("Hazelcast client initialized");
    }

    @PostMapping
    public void increment() {
        counter.incrementAndGet();
    }

    @GetMapping
    public long count() {
        return counter.get();
    }

    @DeleteMapping
    public void reset() throws IOException {
        counter.set(0L);
    }

}
