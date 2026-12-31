package com.saksak.portfolio.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {

        registry.addMapping("/api/**")
                .allowedOrigins(
                        // Local development
                        "http://localhost:3000",

                        // Production
                        "https://full-stack-portfolio-beta-ruddy.vercel.app",

                        // Previous deployment
                        "https://full-stack-portfolio-8gt7mrrsi-visakvoks-projects.vercel.app"
                )
                .allowedMethods("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS")
                .allowedHeaders("*");
    }
}