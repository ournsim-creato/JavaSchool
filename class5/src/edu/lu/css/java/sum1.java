package edu.lu.css.java;

import java.util.Scanner;

public class sum1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int sum = n * (n + 1) / 2;  // formula method

        System.out.println("Sum of first " + n + " numbers is: " + sum);

        sc.close();
    }
}