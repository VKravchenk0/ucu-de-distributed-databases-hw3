package ua.vk.ucu.ddb.server;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.hazelcast.client.HazelcastClient;
import com.hazelcast.client.config.ClientConfig;
import com.hazelcast.core.HazelcastInstance;
import com.hazelcast.map.IMap;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Configuration
public class HazelcastClientConfig {

    @Bean(destroyMethod = "shutdown")
    public HazelcastInstance hazelcastInstance() {
        log.info("Creating Hazelcast client");

        ClientConfig config = new ClientConfig();
        config.setClusterName("dev-cluster");

        config.getNetworkConfig()
              .addAddress("hazelcast-1:5701")
              .addAddress("hazelcast-2:5701")
              .addAddress("hazelcast-3:5701")
              .setRedoOperation(true);

        return HazelcastClient.newHazelcastClient(config);
    }

}
