package com.college;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * StudentSetterInjection Class: Demonstrates SETTER INJECTION
 * @Autowired is applied to the setter method
 * Spring calls the setter method to inject the Certification object after object creation
 */
@Component
public class StudentSetterInjection {

    private int id;
    private String name;
    private String gender;
    private Certification certification;

    public StudentSetterInjection() {
        this.id = 103;
        this.name = "Arjun";
        this.gender = "Male";
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Certification getCertification() {
        return certification;
    }

    @Autowired
    public void setCertification(Certification certification) {
        this.certification = certification;
    }

    public void displayStudent() {
        System.out.println("===== SETTER INJECTION =====");
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Gender: " + gender);
        System.out.println("\nCertification Details:");
        certification.displayCertification();
        System.out.println();
    }
}
