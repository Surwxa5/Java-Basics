package Operators;

import java.util.Scanner;

public class relationalOperator1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a first number");
        int num1 = sc.nextInt();
        System.out.println("Enter a second number");
        int num2 = sc.nextInt();

        if(num1>num2){
            System.out.println("num 1 is greater than num 2");
        }
        else {
            System.out.println("num 2 is greater than num 1");
        }
    }
}
