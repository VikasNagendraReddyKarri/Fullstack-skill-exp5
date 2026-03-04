package com.college;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * MainAppXMLConfig Class: Spring Container initialization using XML Configuration
 * Uses applicationContext.xml for Spring bean configuration and component scanning
 */
public class MainAppXMLConfig {

    public static void main(String[] args) {
        System.out.println("=====================================");
        System.out.println("Spring IoC Container - XML Configuration");
        System.out.println("=====================================\n");

        // Load Spring Container using XML configuration
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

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
