package com.oops_javaa;


class Human_Homo{
    String name ;
    static void funct(){
//        System.out.println(this.name); //you cannot use this in static function !!
    }
    Human_Homo(String name){
        this.name = name ;
    }
}

public class Static_Cl {
    static void main(String[] args) {
        Static_Cl obj = new Static_Cl() ;
// this will throw an error because of the fact that we can't use non static function inside the static function
//        greeting();
//  to use the non static function inside the static function we need a instance of the class to access it !!
//  that means the non static function depends on object
        obj.greeting();
    }

//    non-static function
    void greeting(){
        System.out.println("Hello, world !");
    }
//    another non-static function
    void fun(){
//        Here is a catch----
//        you cannot call a non static function inside the static function without its object
//        but you can call non-static function inside the non-static function without creating the object of its class
//        And this function is an example ofthat, you can see the code editor is showing no errors !!
        greeting();
//        Now the question is why ?
//        Because we know every non-static function inside a class will be called inside a static function at one point
    }
}
