package javaFoundations;

import java.util.Scanner;

public class Question4 {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a length");
        int length = sc.nextInt();
        System.out.println("Enter a breadth");
        int breadth = sc.nextInt();
        int areaofRectangle = length*breadth;
        System.out.println("The area of rectangle is :"+areaofRectangle);

    }

}
