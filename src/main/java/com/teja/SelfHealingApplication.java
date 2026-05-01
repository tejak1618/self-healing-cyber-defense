package com.teja;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling   
public class SelfHealingApplication {

    public static void main(String[] args) {
        SpringApplication.run(SelfHealingApplication.class, args);
    }
}

