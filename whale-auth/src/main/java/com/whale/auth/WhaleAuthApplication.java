package com.whale.auth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class WhaleAuthApplication {

    public static void main(String[] args) {
        SpringApplication.run(WhaleAuthApplication.class, args);
    }
}
