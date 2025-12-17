package com.example.navigation;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.navigation.mapper")
public class NavigationApplication {
    public static void main(String[] args) {
        SpringApplication.run(NavigationApplication.class, args);
    }
}
