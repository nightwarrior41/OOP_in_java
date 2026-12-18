package com.oops_javaa.Singletons;

public class Checking {
    static void main(String[] args) {
       Singleton obj1 = Singleton.getInstance();
       Singleton obj2 = Singleton.getInstance() ;
//       both obj1 and obj2 are pointing at one object and no new object is being created
    }
}
