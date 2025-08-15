package com.example.bst.bst;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
            .allowedOrigins(
                "http://localhost:5500",  // python http.server
                "http://127.0.0.1:5500",
                "http://localhost:5173"   // Vite/React default
            )
            .allowedMethods("GET","POST");
    }
}
