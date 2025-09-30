package com.example.demo;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {
    
    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addViewController("/enlaces_externos").setViewName("enlaces-externos");
    }
}

// Apuntes

// En esta clase se puede configurar la vista para una URL 
// sin necesidad de crear un controlador específico para ello.