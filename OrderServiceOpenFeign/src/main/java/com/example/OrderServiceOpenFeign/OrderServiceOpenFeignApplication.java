package com.example.OrderServiceOpenFeign;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class OrderServiceOpenFeignApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrderServiceOpenFeignApplication.class, args);
    }
}