package com.conditionals;
import java.util.* ;
public class ArmStrong {
    public static void main(String[] args) {
        int a = 0 ; int b = 1 ;
        System.out.print("Enter a number to check : ");
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();
        int temp = num;
        int digitcount = 0;
        int check = 0;
        while(temp > 0){
            temp=Math.floorDiv(temp,10);
            digitcount++;
        }
        if(digitcount == 1){
            System.out.println(num+" is a armstrong number !!");
        }
        else{
            temp = num;
            while(temp > 0){
                 check += Math.pow(temp%10,digitcount);
                 temp=Math.floorDiv(temp,10);
            }
        if (num == check){
            System.out.println(num+" is a armstrong number ! ");
        }else{
            System.out.println(num+" not a armstrong number ! "+check);
        }
        }



    }
}
