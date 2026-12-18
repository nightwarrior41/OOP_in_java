package com.conditionals;
import java.text.DecimalFormat;
import java.util.Scanner;
public class Swtich {
    public static void main(String[] args) {
//        String a = new String("Akshaya") ;
//        String b = new String("Akshaya") ;
//        for objects it is not used for comparing values, it compares references
//        System.out.println(a==b);
//        To compare values of object use another function .equals()
//        System.out.println(a.equals(b));
        DecimalFormat dc = new DecimalFormat("#.00");
        Scanner in = new Scanner(System.in) ;
        System.out.print("Input first operand : ");
        double num1 = in.nextDouble();
        System.out.print("Input the operator : ");
        char op = in.next().trim().charAt(0);
        System.out.print("Input second operand : ");
        double num2 = in.nextDouble();
        switch(op){
            case '+':
                System.out.println((num1)+(op)+(num2)+" = "+(num1+num2));
                break;
            case '-':
                System.out.println((num1)+" "+(op)+" "+(num2)+" "+" = "+" "+(num1-num2));
                break;
            case '*':
                System.out.println((num1)+" "+(op)+" "+(num2)+" "+" = "+" "+dc.format(num1*num2));
                break;
            case '/':
                System.out.println((num1)+" "+" "+(op)+" "+(num2)+" "+" = "+" "+dc.format(num1/num2));
                break;
            case '%':
                System.out.println((num1)+" "+(op)+" "+(num2)+" "+" = "+" "+dc.format((num1)%(num2)));
                break;
            default:
                System.out.println("Invalid operator");

        }

    }
}
