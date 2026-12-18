package com.functions;

public class Shadow {
    static int a = 70 ; //It has the global scope

    static void main(String[] args) {
        System.out.println(a);
        a = 39 ;
        int a = 45 ; // Shadowing the variable a
        fun();
        System.out.println(a); // the value of a initialised inside the main function
        fun2();
    }
    static void fun(){
        System.out.println(a);
        // Altering the global a here and it has nothing to do with the main function as the value is
        // shadowed for that function specially
        a  = 46;
    }
    static void fun2(){
        System.out.println(a); // Taking value of a from it global scope
//        But if initialise a variable by the name a then the global will shadowed for this function too

    }
}
