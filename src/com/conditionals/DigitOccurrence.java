package com.conditionals;
import java.math.BigInteger;
import java.util.Scanner;
public class DigitOccurrence {
    public static void main(String[] args) {
        System.out.print("Enter a large number : ");
        Scanner in = new Scanner(System.in);
        long num = in.nextLong();
        System.out.print("Enter a number to find it's occurrence : ");
        int reqnum = in.nextInt();
        long temp = num;
        int count = 0 ;
        while(temp > 0){
            if(reqnum==temp%10){
                count++ ;
            }
            temp = Math.floorDiv(temp,10);
        }
        System.out.println("The occurrence of the given number is : "+count);

    }
}
