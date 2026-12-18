package com.oops_javaa;

class Pen {

    String colour;
    String type ;

// Non-parameterized constructor
    Pen(){
        System.out.println("Object created Successfully !");
    }

//  copy constructor
    Pen(Pen s2){
        this.colour = s2.colour ;
        this.type = s2.type ;
        System.out.println("copied successfully !");
    }
    public void write(){
        System.out.println("Writing Something !");
    }
    public void pen_color(){
        System.out.println(this.colour);
    }
}

public class OOP {
    public static void main(String[] args) {
//        Creating an object
        Pen pen1 = new Pen() ;
        pen1.colour = "blue" ;
        pen1.type = "gel" ;
//        pen1.write();
//        pen1.pen_color();

        Pen s2 = new Pen(pen1) ; // s2 copy of object pen1
        s2.pen_color() ;
        s2.write() ;

    }
}
