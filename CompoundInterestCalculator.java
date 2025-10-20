package com.codegnan.fundamentals;

import java.util.Scanner;

public class CompoundInterestCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input values
        System.out.print("Enter Principal amount: ");
        double principal = sc.nextDouble();

        System.out.print("Enter Rate of Interest (%): ");
        double rate = sc.nextDouble();

        System.out.print("Enter Time (in years): ");
        double time = sc.nextDouble();

        // Formula: Amount = P × (1 + R/100)^T
        double amount = principal * Math.pow((1 + rate / 100), time);

        // Compound Interest = Amount − Principal
        double compoundInterest = amount - principal;

        // Display results
        System.out.printf("Compound Interest: %.2f%n", compoundInterest);
        System.out.printf("Total Amount: %.2f%n", amount);
        sc.close();
    }
}
