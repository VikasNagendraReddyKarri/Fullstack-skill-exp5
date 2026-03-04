package com.college;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * StudentConstructorInjection Class: Demonstrates CONSTRUCTOR INJECTION
 * @Autowired is applied to the constructor parameter
 * Spring passes the Certification object during object creation via constructor
 * This is the RECOMMENDED approach as it makes dependencies explicit
 */
@Component
public class StudentConstructorInjection {

    private int id;
    private String name;
    private String gender;
    private Certification certification;

    @Autowired
    public StudentConstructorInjection(Certification certification) {
        this.id = 102;
        this.name = "Priya";
        this.gender = "Female";
        this.certification = certification;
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

    public void setCertification(Certification certification) {
        this.certification = certification;
    }

    public void displayStudent() {
        System.out.println("===== CONSTRUCTOR INJECTION =====");
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Gender: " + gender);
        System.out.println("\nCertification Details:");
        certification.displayCertification();
        System.out.println();
    }
}
