package com.functions;
import java.util.* ;
public class ChangeValue {
    static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        change(arr);
        System.out.println(Arrays.toString(arr));

//        Scope of variable in a block inside a method**
        int a = 10;
        int b = 20;
        {
            a=40;
            int c = 12;
            System.out.println((a+b)+" "+c);
        }
        System.out.println((a+b));
    }
    static void change(int[] nums){
        nums[0] = 99;
    }

}
