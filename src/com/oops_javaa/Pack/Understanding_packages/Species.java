package com.oops_javaa.Pack.Understanding_packages;

class Human {
    String name ;
    int age ;
    double salary ;
    boolean married ;
    static long population; //the term static mean it is common for all the objects of this class and act same for all !!
    public Human(String name , int age , double salary , boolean married){
        this.name = name ;
        this.age = age ;
        this.salary = salary ;
        this.married = married ;
        Human.population += 1 ; //why not this keyword here because this property is common to all objects of this class

        System.out.println("Object created successfully !");
    }
}

public class Species {
    static void main(String[] args) {
        System.out.println("Welcome to the earth ");
    }
}
