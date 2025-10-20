package com.codegnan.fundamentals;

	import java.util.Scanner;

	public class SimpleIntrestandTotal {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter Principal amount: ");
	        double principal = sc.nextDouble();

	        System.out.print("Enter Rate of Interest (%): ");
	        double rate = sc.nextDouble();

	        System.out.print("Enter Time (in years): ");
	        double time = sc.nextDouble();

	        double simpleInterest = (principal * rate * time) / 100;
	        double totalAmount = principal + simpleInterest;

	        System.out.printf("Simple Interest: %.2f%n", simpleInterest);
	        System.out.printf("Total Amount: %.2f%n", totalAmount);
	        sc.close();
	    }
	}


