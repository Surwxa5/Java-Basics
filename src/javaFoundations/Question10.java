package javaFoundations;

import java.util.Scanner;

public class Question10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your full name");
        String name = sc.nextLine();
        System.out.println("Enter your registration number");
        int number = sc.nextInt();
        System.out.println("Enter your age");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter your course name");
        String courseName = sc.nextLine();
        System.out.println("no of units registered");
        int units = sc.nextInt();
        System.out.println("Fee per unit");
        int feePerUnit = sc.nextInt();
        boolean fullStudent = true;
        int totalFee = units *feePerUnit;
        System.out.println("Full Name:" +name);
        System.out.println("Registered Number"+number);
        System.out.println("Age:"+age);
        System.out.println("Course Name:"+courseName);
        System.out.println("Number of units registered"+ units);
        System.out.println("Fee per unit"+feePerUnit);
        System.out.println("Total fee:"+totalFee);
        System.out.println("Full student"+fullStudent);


    }
}
