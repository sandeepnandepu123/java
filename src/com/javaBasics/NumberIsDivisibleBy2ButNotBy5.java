package com.statements;

import java.util.Scanner;

public class NumberIsDivisibleBy2ButNotBy5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Number :");
        int number = scanner.nextInt();
        if (number%2==0&&number%5!=0){
            System.out.println("Number is divisible by 2 but not by 5");
        }
        else
            System.out.println("Number is not divisible by neither 2 nor 5");
    }
}
