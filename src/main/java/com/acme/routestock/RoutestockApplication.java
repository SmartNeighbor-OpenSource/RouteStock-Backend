package com.acme.routestock;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class RoutestockApplication {

    public static void main(String[] args) {
        SpringApplication.run(RoutestockApplication.class, args);
    }

}
