package com.akshaya;
import java.text.DecimalFormat;
import java.util.Scanner;
public class Temperature {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Temperature in Degree Celsius : ");
        double temp_in_c = input.nextDouble();
        System.out.println("Converting Temperature in Fahrenheit...");
        double temp_in_fahrenheit = (temp_in_c*(9f/5f))+32;
        DecimalFormat dc = new DecimalFormat("#.00"); //this is used to format the double or float value
        System.out.println("The Temperature in Fahrenheit is : "+dc.format(temp_in_fahrenheit));
//        System.out.printf("The Temperature in Fahrenheit is : %.2f",temp_in_fahrenheit);

    }
}
