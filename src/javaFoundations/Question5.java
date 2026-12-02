package javaFoundations;

import java.util.Scanner;

public class Question5 {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a principle");
        int principle = sc.nextInt();
        System.out.println("Enter a Time");
        int time = sc.nextInt();
        System.out.println("Enter a rate");
        double rate = sc.nextDouble();

        double simpleIntrest = (principle * time * rate)/100;
        System.out.println("The simple intrest is :"+simpleIntrest);



    }
}
