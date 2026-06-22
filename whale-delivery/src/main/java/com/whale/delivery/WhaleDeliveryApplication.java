package com.whale.delivery;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@EnableDiscoveryClient
@ComponentScan(basePackages = {"com.whale.delivery", "com.whale.common"})
public class WhaleDeliveryApplication {

    public static void main(String[] args) {
        SpringApplication.run(WhaleDeliveryApplication.class, args);
    }
}
