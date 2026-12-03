/*
Write a Java program that performs four mathematical operations using separate methods.

Requirements:
1. Create add(int a, int b) to return the sum.
2. Create subtract(int a, int b) to return the difference.
3. Create multiply(int a, int b) to return the product.
4. Create divide(double a, double b) to return the division result.
5. Take two numbers from the user.
6. Call all four methods from main() and display the results.
*/

package Methods.QuestionsPractice;

import java.util.Scanner;

public class Calculator {
    static int add(int num1,int num2){
        return num1+num2;
    }
    static int subtract(int num1,int num2){
        return num1-num2;
    }
    static double divide(double num1,double num2){
        return num1/num2;
    }
    static int multiply(int num1,int num2){
        return num1*num2;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a first number");
        int num1 = sc.nextInt();
        System.out.println("Enter a second number");
        int num2 = sc.nextInt();

        System.out.println("Addition:"+add(num1,num2));
        System.out.println("Subtraction:"+subtract(num1,num2));
        System.out.println("division:"+divide(num1,num2));
        System.out.println("Multiply:"+multiply(num1,num2));
    }
}
