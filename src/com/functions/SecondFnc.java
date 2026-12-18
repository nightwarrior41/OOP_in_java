package com.functions;

public class SecondFnc {
    static void change(String naam){
        System.out.println(naam);
        naam = "Akshaya" ; //creates a new object
        System.out.println(naam);
    }
    public static void main(String[] args) {
        String naam = "Narayan" ;
        change(naam); // passed by value
        System.out.println(naam);

    }
}
