package com.oops_javaa.properties.inheritence;
// Uses all the properties of Box class
public class BoxWeight extends Box { //inheriting the Box class
    double weight ;
    BoxWeight(){
        this.weight = -1 ;
    }

    public BoxWeight(double l, double b, double h, double weight) { //inheriting l,b,h from the parent
        super(l, b, h); //what is this ?
        //what super is doing here is calling the constructor of the box class with these field in it
        //so super is used to initialise the value in parent class

        //note - say if we make one of the field private here even then super will help us initialising the field as
        // child is not initialising it, actually the parent is doing this
        this.weight = weight;
    }
    public BoxWeight(BoxWeight other){
        super(other); // so basically it is referring to the copy constructor of box class but again with the ref type of box
// it has the same logic as the refrence type box and the the actual object are of boxweight hence it has no idea about the weight
// because when you click on super it refers to the copy constructor of box class which has the type box but the object passed is boxweight
//        logically this is what happening : Box other = new BoxWeight(...);
        this.weight = other.weight ;
    }
    public static void greeting(){
        System.out.println("this is boxweight");
    }
}
