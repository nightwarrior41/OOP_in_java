package com.oops_javaa;

class Test{
    String name ;
    @Override
    public String toString(){
        String s = "Created my own tostring method to print something if my object is being printed out !";
        return s;

    }
}
public class Strings {
    static void main(String[] args) {
        Test a = new Test();
        System.out.println(a);
    }
}
