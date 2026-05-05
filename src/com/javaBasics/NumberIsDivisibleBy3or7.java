package com.statements;

import java.util.Scanner;

public class NumberIsDivisibleBy3or7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter number : ");
        int number = scanner.nextInt();
        if (number%3==0||number%7==0)
            System.out.println("Number is divisible by 3 or 7 ");
        else
            System.out.println("Number is not divisible by 3 or 7");
    }
}
