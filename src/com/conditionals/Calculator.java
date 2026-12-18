package com.conditionals;
import java.util.* ;
public class Calculator {
    public static void main(String[] args) {
        int ans = 0 ;
        Scanner in = new Scanner(System.in);
        System.out.println("Press X or x to end the program");
        while(true){
            System.out.print("Enter a operator to calculate : ");
            char op = in.next().trim().charAt(0);
            if(op == '+' || op == '-' || op == '*' || op =='/' || op == '%'){
                System.out.print("Input first number : ");
                int num1 = in.nextInt();
                System.out.print("Input second number : ");
                int num2 = in.nextInt() ;
                if(op=='+'){
                    ans = num1+num2;

                }
                if(op=='/') {
                    if (num2 != 0) {
                        ans = num1 / num2;
                    } else {
                        System.out.println("Division by 0 error !");
                    }
                }
                if(op=='-'){
                    ans = num1-num2;
                }
                if(op=='*'){
                    ans = num1*num2;

                }
                if(op=='%'){
                    ans = num1 % num2;
                }
                System.out.println("Answer: "+ans);
            }else if(op == 'x' || op == 'X'){
                break ;
            }else{
                System.out.println("Invalid operator !!");
            }
        }
    }
}
