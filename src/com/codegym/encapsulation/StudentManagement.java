package com.codegym.encapsulation;

public class StudentManagement {
    
    public static void main(String[] args) {
        Student studentA = new Student(1, "Alice", 18, false);
        // studentA.age = -19;
        // System.out.println(studentA);

        studentA.setAge(-19);
        System.out.println(studentA);

        studentA.setAge(19);
        System.out.println(studentA);
    }
}
