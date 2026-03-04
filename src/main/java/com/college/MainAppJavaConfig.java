package com.college;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * MainAppJavaConfig Class: Spring Container initialization using Java Configuration
 * Uses AppConfig.java class for Spring bean configuration and component scanning
 * This is the modern approach - no need for XML configuration files
 */
public class MainAppJavaConfig {

    public static void main(String[] args) {
        System.out.println("=====================================");
        System.out.println("Spring IoC Container - Java Configuration");
        System.out.println("=====================================\n");

        // Load Spring Container using Java configuration
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        System.out.println("Spring Container loaded successfully!\n");

        // Retrieve and display Field Injection example
        StudentFieldInjection studentField = context.getBean(StudentFieldInjection.class);
        studentField.displayStudent();

        // Retrieve and display Constructor Injection example
        StudentConstructorInjection studentConstructor = context.getBean(StudentConstructorInjection.class);
        studentConstructor.displayStudent();

        // Retrieve and display Setter Injection example
        StudentSetterInjection studentSetter = context.getBean(StudentSetterInjection.class);
        studentSetter.displayStudent();

        System.out.println("=====================================");
    }
}
