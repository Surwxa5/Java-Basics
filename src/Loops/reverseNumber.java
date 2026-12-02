package Loops;

import java.util.Scanner;

public class reverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a integer");
        int numbers = Integer.parseInt(sc.nextLine());

       int lastDigit;

       int reverseNumber=0;

       while (numbers>0){
           lastDigit = numbers%10;
           reverseNumber = reverseNumber *10 +lastDigit;
           numbers = numbers/10;
       }
        System.out.println("The reverse of a number is :"+reverseNumber);


    }
}
