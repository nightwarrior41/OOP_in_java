package com.functions;

import java.util.Arrays;

public class VarArgs {
    static void main(String[] args) {
        fun(1,2,3,4,5,6,6,7);
    }
    static void fun(int ...v){ // it will take an array of elements of same type
        System.out.println(Arrays.toString(v));
    }
//    Note for passing multiple type of argument we have to do this and make sure for input float variable arg
//    you should write it off at the end not in the middle or in the starting and variable arg will take float
//    in this case

//    static void fun2(String a, int b , float ...g){
//        System.out.println(Arrays.toString(g));
//        System.out.println(a+" "+b);
//    }
}
