package javaFoundations;

import java.util.Scanner;

public class Question7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        double number = sc.nextDouble();
        int intNum = (int) number;
        long longNum = (long) intNum;
        System.out.println( intNum);
        System.out.println( longNum);
    }
}
