package com.oops_javaa.properties.inheritence;

public class Main {
    static void main(String[] args) {
        Box box = new Box(4.5,2.3,7.7) ;
        Box box2 = new Box(box) ;
        System.out.println(box.l+" "+box.b+" "+box.h);
        System.out.println(box2.l+" "+box2.b+" "+box2.h);

//        The child can access the properties of parent but vice versa cant be done
        BoxWeight bw = new BoxWeight();
        System.out.println(bw.l+" "+bw.weight+" "+bw.h+" "+bw.b);

//        Referencing parent but creating the child object
        Box box3 = new BoxWeight(23,34,12,45);// it is actually a reference type of box and it is referencing to boxweight
        System.out.println(box3.h);
//        since the object type is referencing to Box class so it cant use things which are in the child lobby
//        System.out.println(box3.weight);
//        So actually it is the type of object that determines what properties can be accessed

//        BoxWeight box5 = new Box(2,3,4,5);
//        System.out.println(box5);
//        There are many variable in both parents and child classes
//        you are given access to variables that are in the ref type i.e. BoxWeight
//        hence, you should have access to weight variable
//        this also means, that the ones you are trying to access should be initialised
//        but here, when the obj itself is of type parent class, how will you call the constructor of the child class
//        i.e. parent class has no idea about weight and hence you will get error


        box3.greeting(); // static functions can't be overridden
        bw.greeting();// but  can be inherited
        box.greeting();
    }
}
