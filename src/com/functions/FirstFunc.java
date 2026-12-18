package com.functions;
import java.util.* ;
public class FirstFunc {
    static void sum(){
        Scanner in = new Scanner(System.in) ;
        System.out.print("Enter first number : ");
        int num1 = in.nextInt();
        System.out.print("Enter second number : ");
        int num2 = in.nextInt();
        System.out.println("The sum is :"+ " " +(num1+num2));
    }
    static String greeting(){
        String greets = "Hello world";
        return greets ;
    }
    static String personalised(String name){
        String msg = "Hello "+name ;
        return msg;
    }
   public static void main(String[] args) {
//        sum() ;
//        String msg = greeting();
//       System.out.println(msg);
       String msg = personalised("Akshaya");
       System.out.println(msg);
    }
}
