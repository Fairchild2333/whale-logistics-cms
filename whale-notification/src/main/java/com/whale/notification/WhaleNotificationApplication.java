package com.whale.notification;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@EnableDiscoveryClient
@ComponentScan(basePackages = {"com.whale.notification", "com.whale.common"})
public class WhaleNotificationApplication {

    public static void main(String[] args) {
        SpringApplication.run(WhaleNotificationApplication.class, args);
    }
}
