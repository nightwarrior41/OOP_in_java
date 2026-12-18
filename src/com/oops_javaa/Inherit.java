package com.oops_javaa;

class Shape{
    public void Display(){
        System.out.println("Displays the shape");
    }

}

class Triangle extends Shape{
    public void area(double l, double h){
        System.out.println(0.5*l*h);
    }
}

class Equilateral_triangle extends Triangle {
    public void side(int s1,int s2, int s3){
        if (s1 == s2 && s2 == s3){
            System.out.println("That fucking thing is an equilateral Triangle");
        }
    }
}

public class Inherit {
    public static void main(String[] args) {
        Equilateral_triangle t1 = new Equilateral_triangle();
        t1.area(23,12);
        t1.side(12,12,12);
        t1.Display();
        Shape t2 = new Shape() ;
        t2.Display();

    }
}
