package com.oops_javaa;

class B{
    int num = 10 ;
    String name ;
    B(String name){
        System.out.println("Object created successfully !");
        this.name = name ;
    }

//  In java there is no such thing that helps us destroy the object manually because java do this automatically
//  through its Garbage collection but we can tell java what action to perform when java is removing the
//  garbage from the memory
@Override
protected void finalize() throws Throwable{
//        try{
//    System.out.println("Object is destroyed");
//        }
//        finally{
//            super.finalize();
//        }
        System.out.println("Object is destroyed");
}
}

public class Destructors {
    static void main(String[] args) {
        A obj ;
        for(long i = 0 ; i < 1000000000000L ; i++){
            obj = new A("Random Shit") ;
        }
    }
}
