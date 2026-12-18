package com.conditionals;
import java.util.Scanner;
public class ConditionStatement {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
//        System.out.print("Enter your age : ");
//        int age = input.nextInt();
//        if (age < 18){
//            System.out.println("You can not vote");
//        }
//        else{
//            System.out.println("You can vote !");
//        }
        System.out.print("Enter the year : ");
        int year = input.nextInt();
        if(year%4 == 0){
            if(year%100 == 0 && year%400 == 0){
                System.out.print("The year is a leap year");
            }
            else if(year%100 != 0){
                System.out.println("The year is a leap year");
            }
            else{
                System.out.println("Not a leap year");
            }
        }
        else{
            System.out.println("The year is not a leap year");
        }


    }
}
