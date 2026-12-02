package DecisionMaking;

import java.util.Scanner;

public class Fizz_Buzz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number");
        int number = Integer .parseInt(sc.nextLine());

        if (number%3 == 0 && number%5 == 0){
            System.out.println("Fizz_Buzz");
        }

         else if(number%3 == 0){
            System.out.println("Fizz");
        }

        else if (number%5 == 0){
            System.out.println("Buzz");
        }

        else {
            System.out.println("Number is not divisible by 3 and 5");
        }

    }
}
