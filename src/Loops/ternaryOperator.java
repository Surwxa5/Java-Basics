package Loops;

import java.util.Scanner;

public class ternaryOperator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int number = Integer.parseInt(sc.nextLine());
       String x= (number>0)?"positive":"negative";

        System.out.println(x);
    }
}
