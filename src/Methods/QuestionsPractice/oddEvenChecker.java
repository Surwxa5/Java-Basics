package Methods.QuestionsPractice;

import java.util.Scanner;

public class oddEvenChecker {
    static int  getNumber(){
        Scanner sc = new Scanner(System.in);
        int num=sc.nextInt();
        return num;

    }
    static boolean isEven(int number){
        if (number % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }
    static void displayResult(boolean result){
        if(result){
            System.out.println("The number is even");
        }
        else{
            System.out.println("The number is odd");
        }
    }


    public static void main(String[] args) {
        int number = getNumber();
        boolean result = isEven(number);
        displayResult(result);
    }
}
