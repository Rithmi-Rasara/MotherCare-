package com.nibm.mothercare.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Paths;

@Configuration
public class FileStorageConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        String uploadPath = Paths.get(
                "uploads",
                "medical-reports"
        ).toAbsolutePath().normalize().toUri().toString();

        registry.addResourceHandler("/uploads/medical-reports/**")
                .addResourceLocations(uploadPath);
    }
}