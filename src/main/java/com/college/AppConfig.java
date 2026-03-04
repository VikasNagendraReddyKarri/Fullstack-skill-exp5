package com.college;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * AppConfig Class: Java-based Spring Configuration
 * This class replaces the XML configuration file (applicationContext.xml)
 * @Configuration marks this class as a Spring configuration class
 * @ComponentScan enables Spring to automatically detect @Component and @Service classes
 */
@Configuration
@ComponentScan(basePackages = "com.college")
public class AppConfig {
    // Configuration class - no beans need to be explicitly defined here
    // Spring will auto-detect all @Component classes in the "com.college" package
}
