package com.home.practice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class WiremockDemoApplication {

    public static void main(String[] args) {
        try {
            new SpringApplicationBuilder(WiremockDemoApplication.class)
                    .web(WebApplicationType.NONE).run(args);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
