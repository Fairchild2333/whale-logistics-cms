package com.whale.detention;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@EnableDiscoveryClient
@ComponentScan(basePackages = {"com.whale.detention", "com.whale.common"})
public class WhaleDetentionApplication {

    public static void main(String[] args) {
        SpringApplication.run(WhaleDetentionApplication.class, args);
    }
}
