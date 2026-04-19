package com.practice.iSys;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public String appHead() {
        return "MSG: ";
    }
}
