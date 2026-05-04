package com.javaBasics;

import java.util.Scanner;

public class RelationalOperators {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter first value : ");
        double num1 = scanner.nextDouble();
        System.out.println("Enter second number : ");
        double num2 = scanner.nextDouble();
        System.out.println("The result b/w two numbers num1>num2 : " + (num1>num2));
        System.out.println("The result b/w two numbers num1<num2 : " + (num1<num2));
        System.out.println("The result b/w two numbers num1<=num2 :  " + (num1<=num2));
        System.out.println("The result b/w two numbers num1>=num2 : " + (num1>=num2));
        System.out.println("The result b/w two numbers num1==num2 : " + (num1==num2));
        System.out.println("The result b/w two numbers num1!=num2 : " + (num1!=num2));
    }
}
