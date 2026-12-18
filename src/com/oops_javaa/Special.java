package com.oops_javaa;
class C{
    String name ;
    C(String name){
        this.name = name ;
    }

}

public class Special {
    static void main(String[] args) {
        C obj = new C("Shiv") ;
        System.out.println(obj);
        obj.toString();
    }
}
