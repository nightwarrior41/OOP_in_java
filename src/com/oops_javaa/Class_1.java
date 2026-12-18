package com.oops_javaa;

//example of default constructor which we didnt create

//class Student{
//    String name ;
//    int Roll ;
//    int marks ;
//}
//
//public class Class_1 {
//    static void main(String[] args) {
////        Student student1 ; //Declare ref. ot object
////        student1 = new Student() ; //allocates a box object
////        Better way of creating object
//        Student student1 = new Student() ;//Student() after new keyword is our constructor
//        student1.name = "Akshaya" ;
//        student1.Roll = 12 ;
//        student1.marks = 96 ;
//
//
//    }
//}

// A better way of doing the same thing with parameterized constructor

class Student {
    String name ;
    int roll ;
    int marks ;
//    parameterised Constructor -  a special type of method which did not need any return type and has a special meaning to the class
    Student(String name, int roll , int marks){
        this.name = name ;
        this.roll = roll ;
        this.marks = marks ;

    }
//    creating a display method
    public void Display(){
        System.out.println("Name:"+" "+name+"\n"+"Roll No:"+" "+roll+"\n"+"Marks Obtained:"+" "+marks);
    }
}

public class Class_1{
    static void main(String[] args) {
        Student student1 = new Student("Akshaya",12,96) ;
        student1.Display() ;
    }
}
