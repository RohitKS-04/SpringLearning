package com.example.autowire.annotate;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.example.autowire.annotate")
public class AppConfig {
}
