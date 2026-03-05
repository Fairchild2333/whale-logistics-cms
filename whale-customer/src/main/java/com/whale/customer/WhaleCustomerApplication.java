package com.whale.customer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class WhaleCustomerApplication {

    public static void main(String[] args) {
        SpringApplication.run(WhaleCustomerApplication.class, args);
    }
}
