package com.codegnan.fundamentals;


import java.util.Scanner;

public class Studentdetails {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking student details as input
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        int rollNumber = sc.nextInt();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine(); // consume leftover newline

        System.out.print("Enter Grade: ");
        String grade = sc.nextLine();

        // Displaying student details
        System.out.println("\n--- Student Details ---");
        System.out.println("Name       : " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Age        : " + age);
        System.out.println("Grade      : " + grade);
        Scanner scanner = null;
		scanner.close();
    }
}
