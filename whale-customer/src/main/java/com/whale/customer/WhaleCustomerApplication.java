package com.whale.customer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@EnableDiscoveryClient
@ComponentScan(basePackages = {"com.whale.customer", "com.whale.common"})
public class WhaleCustomerApplication {

    public static void main(String[] args) {
        SpringApplication.run(WhaleCustomerApplication.class, args);
    }
}
