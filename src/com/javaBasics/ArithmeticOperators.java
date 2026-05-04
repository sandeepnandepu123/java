package com.javaBasics;

import java.util.Scanner;

public class ArithmeticOperators {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter first number : ");
        int value1 = scanner.nextInt();
        System.out.println("Enter second number : ");
        int value2 = scanner.nextInt();
        System.out.println("The addition of two numbers are : " + (value1+value2));
        System.out.println("The subtraction of two numbers are : " + (value1-value2));
        System.out.println("The multiplication of two numbers are : " + (value1*value2));
        System.out.println("The Division of two numbers are : " + (value1/value2));
        System.out.println("The Modula of two numbers are : " + (value1%value2));

    }
}
