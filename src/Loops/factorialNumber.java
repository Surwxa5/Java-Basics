package Loops;

import java.util.Scanner;

public class factorialNumber {
    public static void main(String[] args) {
          int factorial = 1;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int number = Integer.parseInt(sc.nextLine());
         for(int i = 1;i<=number;i++){
             factorial = factorial *i;

         }
        System.out.println(factorial);
        System.out.println("Fibonancies series");
         int firstNumber = 0;
         int secondNumber = 1;

         for(int i =1;i<=number;i++){
             System.out.println(firstNumber+"");
             int nextNumber = firstNumber+secondNumber;

             firstNumber = secondNumber;
             secondNumber = nextNumber;
         }
    }
}
