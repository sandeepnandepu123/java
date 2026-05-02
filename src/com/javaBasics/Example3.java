package com.javaBasics;

import java.util.Scanner;

public class Example3 {
    int age = 0;
    public static void main(String[] args) {
   Scanner scanner = new Scanner(System.in);
        System.out.println("enter your age..");
        int age = scanner.nextInt();
        if (age>=18){
            System.out.println("you are eligible to vote");
        }
        else {
            System.out.println("you are not eligible to vote");
        }
    }
}
