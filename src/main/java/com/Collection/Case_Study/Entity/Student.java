package com.Collection.Case_Study.Entity;

public class Student {
    static long counter;
    final long id;
    String name;
    byte age;
    float marks;

    public Student(String name, byte age, float marks) {
        this.id = ++counter;
        this.name = name;
        this.age = age;
        this.marks = marks;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public byte getAge() {
        return age;
    }

    public float getMarks() {
        return marks;
    }

    public void setMarks(float marks) {
        this.marks = marks;
    }

    public String toString() {
        return "Student: " + id + " " + name + " " + age + " " + marks + "\n";
    }
}
