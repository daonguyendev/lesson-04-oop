package com.codegym.encapsulation;

public class Student {
    private int id;
    private String name;
    private int age;
    private boolean isMarried;

    public Student() {}

    public Student(int id, String name, int age, boolean isMarried) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.isMarried = isMarried;
    }

    public Student(String name, int age, boolean isMarried) {
        this.name = name;
        this.age = age;
        this.isMarried = isMarried;
    }

    public int getId() {
        return this.id;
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

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Invalid age!!!");
        }
    }

    public boolean isMarried() {
        return isMarried;
    }

    public void setMarried(boolean isMarried) {
        this.isMarried = isMarried;
    }

    @Override
    public String toString() {
        return "Student [id=" + id + ", name=" + name + ", age=" + age + ", isMarried=" + isMarried + "]";
    }
}