package com.Loops;

import java.util.Scanner;

public class PrintEvenNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Number :");
        int number = scanner.nextInt();
        for (int i=1 ; i<=number; i++){
            if (i%2==0)
                System.out.println(i);
        }
    }
}
