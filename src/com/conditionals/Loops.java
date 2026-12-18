package com.conditionals;
import java.util.Scanner;
public class Loops {
    public static void main() {
        Scanner input = new Scanner(System.in);
//        System.out.println("Enter any number : ");
//        int num = input.nextInt();
//        while(num > 10){
//            System.out.println(num);
//            num--;
//        }

        int a = input.nextInt();
        int b = input.nextInt() ;
        int c = input.nextInt();
        int max = 0 ;
        if (a>b){
            max = a ;
        }
        else{
            max = b;
        }
        if (max < c) {
            max = c;
        }
        System.out.println(max);

        System.out.println("Enter you name : "+input.nextInt(2));

        }
}
