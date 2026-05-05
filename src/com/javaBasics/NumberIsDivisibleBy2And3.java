package com.statements;

import java.util.Scanner;

public class NumberIsDivisibleBy2And3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter A Number : ");
        int number = scanner.nextInt();
        if (number%2==0&&number%3==0){
            System.out.println("Number is divisible by 2 & 3");
        }
        else
            System.out.println("Number is not divisible by 2 & 3 ");
    }
}
