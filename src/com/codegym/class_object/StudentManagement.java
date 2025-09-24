package com.codegym.class_object;

public class StudentManagement {
    
    public static void main(String[] args) {
        Student sA = new Student(1, "Tý", 18);
        Student sB = new Student(2, "Tèo", 18);
        Student sC = new Student(3, "Tồ", 18);

        System.out.println(sA);
        System.out.println(sB);
        System.out.println(sC);

        Student sD = new Student();
        System.out.println(sD);

        System.out.println(sB.name);
        System.out.println(sC.toString());
    }
}
