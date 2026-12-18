package com.oops_javaa.Singletons;

public class Singleton {
    private Singleton(){
        System.out.println("Singleton class created successfully !! ");
    }
    private static Singleton instance ; //the instance is not dependent on its class as we are having the singleton class
    public static Singleton getInstance(){ // to access it in static function for one instantiation
        if(instance == null) {
            System.out.println("To access this one instance or object ");
            instance = new Singleton() ;
        }
        return instance ;
    }
}
