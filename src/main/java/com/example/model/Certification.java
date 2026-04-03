package com.example.model;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id;
    private String name;
    private String dateOfCompletion;

    public Certification() {
        this.id = 101;
        this.name = "Java Spring Boot";
        this.dateOfCompletion = "2026-04-01";
    }

    public String toString() {
        return "Certification [id=" + id + ", name=" + name +
                ", dateOfCompletion=" + dateOfCompletion + "]";
    }
}
