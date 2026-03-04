package com.dangerarmy.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class empConfig {
    
    @Bean
    public String welcomeMessage(){
        return "<h1>Welcome to Employee details page!</h1>";
    }
}
