package com.pixel0.Ex3.model;


import com.fasterxml.jackson.annotation.JsonView;

public class User {
    public interface student {};
    public interface teacher extends student {};

    @JsonView(student.class)
    private int roll;

    @JsonView(student.class)
    private String name;

    @JsonView(teacher.class)
    private int age;

    @JsonView(teacher.class)
    private String stream;

    public User(int roll,String name,int age,String stream){
        this.roll = roll;
        this.name = name;
        this.age = age;
        this.stream = stream;
    }

    public String getName(){
        return name;
    }
}
