package com.github.taller.sbvlaidations;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

@SpringBootApplication(exclude = {SecurityAutoConfiguration.class})
public class SbVlaidationsApplication {

    public static void main(String[] args) {
        SpringApplication.run(SbVlaidationsApplication.class, args);
    }

}
