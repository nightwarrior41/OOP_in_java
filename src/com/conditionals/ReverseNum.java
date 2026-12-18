package com.conditionals;
import java.util.Scanner ;
public class ReverseNum {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in) ;
        System.out.print("Enter a number to check whether it is a palindrome or not : ");
        int n = in.nextInt() ;
        int rev = 0 ;
        int temp = n ;
//        Reversing a number
        while(temp > 0){
            rev = rev*10 + temp%10 ;
            temp/=10; // or Math.floordiv(temp,10)
        }
        if(rev == n){
            System.out.print("Yes, " + rev + " is a palindrome");
        }else{
            System.out.println("No, "+n+" is not a palindrome !!");
        }



    }
}
