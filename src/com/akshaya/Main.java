package com.akshaya;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, world");
//        How to take input in java
        System.out.print("Enter your name: ");
        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        int num = sc.nextInt();
        System.out.println("Hello"+" "+name+" !"+num);

    }
}
