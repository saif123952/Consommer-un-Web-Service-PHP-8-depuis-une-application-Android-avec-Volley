package com.example.lab9.beans;

import androidx.annotation.NonNull;

public class Student {
    private int id;
    private String lastName;
    private String firstName;
    private String city;
    private String gender;

    public Student() {}

    public Student(int id, String lastName, String firstName, String city, String gender) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.city = city;
        this.gender = gender;
    }

    // Getters and Setters (even if GSON doesn't strictly need them, it's good practice)
    public int getId() { return id; }
    public String getLastName() { return lastName; }
    public String getFirstName() { return firstName; }
    public String getCity() { return city; }
    public String getGender() { return gender; }

    @NonNull
    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", lastName='" + lastName + '\'' +
                ", firstName='" + firstName + '\'' +
                ", city='" + city + '\'' +
                ", gender='" + gender + '\'' +
                '}';
    }
}
