package com.conditionals;
import java.util.* ;
public class Trial {
    public static void main(){
        Long num =1121314242342L;
        String s = Long.toString(num);
        System.out.println(num.getClass()+" "+s.getClass());
        int x = 15 ;
        String s1 = String.valueOf(x) ;
        String s2 = Integer.toString(x);
        System.out.println(s1+" "+s1.getClass());
        System.out.println(s2+" "+s2.getClass());

//        The toString or valueOf string function is used to covert any given type into a string type
//        and that will be reflected in the class of the converted which will be String

//        Although we have one more fancy way of conversion which is we can just concatenate any type with empty string
//        and that will give you a string value of the type
    }
}
