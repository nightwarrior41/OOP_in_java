package com.oops_javaa.Pack.Understanding_packages;

//Unnderstanding packages and the scopes of different java classes with different access modifiers and keywords
public class Checks {
    static void main(String[] args) {
        Human anish = new Human("Anish",29,91000.45,false);
        System.out.println(anish.population);
        Human anisha = new Human("Anisha",22,150000,false);
        System.out.println(anisha.population);
    }
}
