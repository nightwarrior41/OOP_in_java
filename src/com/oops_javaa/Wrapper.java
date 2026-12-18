package com.oops_javaa;

public class Wrapper {
    static void main(String[] args) {
        final A akshaya = new A("Akshaya");
//        You can do this
        akshaya.name = "Rohan";
//        But can not change this
//        askhaya = new A("Rajesh") ;
        System.out.println(akshaya.name);
    }
}

class A{
    String name ;
    A(String name){
        this.name = name ;
    }
}