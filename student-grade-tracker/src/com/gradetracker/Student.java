package com.gradetracker;

public class Student {
    private String name;
    private float grade;

    public Student(String name, float grade) {
        setName(name);
        setGrade(grade);
    }

    public String getName() { return name; }
    public float getGrade() { return grade; }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Name cannot be null or empty.");
        this.name = name.trim();
    }

    public void setGrade(float grade) {
        if (grade < 0)
            throw new IllegalArgumentException("Grade cannot be negative.");
        this.grade = grade;
    }
}
