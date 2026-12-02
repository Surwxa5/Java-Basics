package Loops;

import java.util.Scanner;

public class palindromeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number");
        int numbers = Integer.parseInt(sc.nextLine());

        int orginalNumber = numbers;

        int palindromeNumber = 0;

        int digit ;

        while (numbers>0) {
            digit = numbers%10;
            palindromeNumber = palindromeNumber * 10 +digit;
            numbers = numbers/10;

        }
        System.out.println(palindromeNumber);

       if(palindromeNumber == orginalNumber){
           System.out.println("This is a palindrome number");
       }
       else {
           System.out.println("This is not a palindrome number");
       }
    }
}
