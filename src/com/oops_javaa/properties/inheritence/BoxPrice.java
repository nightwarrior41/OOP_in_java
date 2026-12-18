package com.oops_javaa.properties.inheritence;

public class BoxPrice extends BoxWeight {
    double cost ;

    public BoxPrice(){
        super() ;
        this.cost = -1 ;
    }
    public BoxPrice(double l,double b,double h,double weight, double cost){
        super(l,b,h,weight) ;
        this.cost = cost ;
    }
    public BoxPrice(BoxPrice other){
        super(other);
        this.cost = other.cost ;
    }

}
