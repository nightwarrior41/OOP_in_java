package com.oops_javaa;

public class StaticBlock {
    static int a = 5 ;
    static int b ;

//    Initialising the static block
    static{
    System.out.println("We are inside the static block !");
    System.out.println("And it only run once, whenever the first instance of this class will be created !");
    System.out.println("i.e. when the class gets loaded for the first time");
    b=a*4 ;
    }

    static void main(String[] args) {
        StaticBlock obj = new StaticBlock() ;
        System.out.println(obj.a + " "+obj.b);
        obj.b+=3 ;
        System.out.println(obj.a + " "+obj.b);

        // this proves that static block only run once when the first object is being created
        StaticBlock obj2 = new StaticBlock();
        System.out.println(obj2.a+" "+obj2.b);

    }
}
