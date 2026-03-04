package com.college;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * StudentFieldInjection Class: Demonstrates FIELD INJECTION
 * @Autowired is applied directly to the field
 * Spring injects the Certification object after the constructor is called
 */
@Component
public class StudentFieldInjection {

    private int id;
    private String name;
    private String gender;

    @Autowired
    private Certification certification;

    public StudentFieldInjection() {
        this.id = 101;
        this.name = "Rahul";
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

    public void setCertification(Certification certification) {
        this.certification = certification;
    }

    public void displayStudent() {
        System.out.println("===== FIELD INJECTION =====");
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Gender: " + gender);
        System.out.println("\nCertification Details:");
        certification.displayCertification();
        System.out.println();
    }
}
