package com.Loops;

import java.util.Scanner;

public class NumbersWithDoWhileLoop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Number");
        int number = scanner.nextInt();
        int i = 1;
        do {
            System.out.println(i);
            i++;
        }
        while (i<=number);
    }
}
