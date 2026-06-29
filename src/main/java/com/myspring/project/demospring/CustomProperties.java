package com.myspring.project.demospring;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import lombok.Data;

@Data
@Configuration
@ConfigurationProperties(prefix = "com.myspring.project.demospring")
public class CustomProperties {
    private String apiUrl;
}
