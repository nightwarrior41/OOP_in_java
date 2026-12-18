package com.oops_javaa.properties.inheritence;

public class Box {
    double l ;
    double b ;
    double h ;

    Box(){
        this.l = -1 ;
        this.b = -1 ;
        this.h = -1 ;
    }

    Box(double l,double b,double h){
        super(); //although the box has no parent bu still it shows no error because of the internal implementation of java
//        The parent class must initialised first inside the the child class i.e. super() should be written first then all the other parts !
        this.l = l ;
        this.b = b ;
        this.h = h ;
    }

//    Cube
    Box(double side) {
        this.l = side ;
        this.h = side ;
        this.b = side ;
    }

//    Copy constructor
    Box (Box old){
        this.l = old.l ;
        this.b = old.b ;
        this.h = old.h ;
    }

    public static void greeting(){
        System.out.println("this is box");
    }
}
