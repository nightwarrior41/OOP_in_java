package com.oops_javaa;

class Students {
    int roll ;
    String name ;
    int marks ;
    Students() {
//        this is a default value when no value passed to the object
        this (999,"default-Joe",100) ;
    }
    Students(int roll , String name , int marks ){
        this.roll = roll ;
        this.name = name ;
        this.marks = marks ;
    }
    public void Display(){
        System.out.println("Name:"+" "+name+"\n"+"Roll No:"+" "+roll+"\n"+"Marks Obtained:"+" "+marks);
    }
}

public class Chain {
    static void main(String[] args) {
        Students s1 = new Students() ;
        s1.Display();
        Integer a = 12 ;
    }
}
