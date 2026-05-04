package com.javaBasics;

import java.util.Scanner;

public class LogicalOperators {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int result1 = scanner.nextInt();
        System.out.println("Enter number : ");
        int result2 = scanner.nextInt();
        System.out.println("The result of result1<100 && result2>200 :"+(result1<100&&result2>200));
        System.out.println("The result of result1<100|| result2>200 : "+(result1<100||result2>200));
        System.out.println("The result of result1<100!result2>200 : "+!(result1<100 && result2>200));

    }
}
