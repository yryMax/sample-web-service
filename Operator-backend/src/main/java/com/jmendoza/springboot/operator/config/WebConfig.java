package com.jmendoza.springboot.operator.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;


@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/2fa/**")
                .allowedOrigins("http://localhost:8080")  // Vue项目的地址
                .allowedMethods("GET", "POST", "PUT", "DELETE");
        registry.addMapping("/api/**")
                .allowedOrigins("http://localhost:8080")  // Vue项目的地址
                .allowedMethods("GET", "POST", "PUT", "DELETE");
    }

}
