package com.conditionals;

import java.util.Scanner;
public class Fibonacci {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in) ;
        System.out.print("Enter a number : ");
        int num = in.nextInt();
        int a = 0;int b=1;int nth = num;
        if(num <= 2 ){
            if(num == 1){
                System.out.println("The 1st fibonacci number is : "+a);
            }
            System.out.println("The 2nd fibonacci number is : "+b);
        }else{
            while(num>2){
             int temp = b;
             b +=a ;
             a= temp;
             num--;
            }
            if(nth == 3){
                System.out.println("3rd fibonacci number is "+b);
            }else {
                System.out.println(nth + "th fibonacci number is " + b);
            }
        }

    }
}
