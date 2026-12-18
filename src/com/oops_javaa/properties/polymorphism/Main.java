package com.oops_javaa.properties.polymorphism;

public class Main {

    static void main(String[] args) {
        Triangle t1 = new Triangle();
        t1.area() ;
        Shapes s1 = new Triangle();
        s1.area() ;
    }
}
