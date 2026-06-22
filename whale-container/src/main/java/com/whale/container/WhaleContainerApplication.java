package com.whale.container;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@EnableDiscoveryClient
@ComponentScan(basePackages = {"com.whale.container", "com.whale.common"})
public class WhaleContainerApplication {

    public static void main(String[] args) {
        SpringApplication.run(WhaleContainerApplication.class, args);
    }
}
