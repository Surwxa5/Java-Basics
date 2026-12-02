package DecisionMaking;

import java.util.Scanner;

public class switchStatement {
    public static void main(String[] args) {
        double result;
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a first number");
        double firstNum = sc.nextInt();

        System.out.println("Enter a second number");
        double secondNum = sc.nextInt();

        System.out.println("Enter a operator");
        char operator = sc.next().charAt(2);

        switch (operator) {
            case '+':
                result = firstNum + secondNum;
                System.out.println("The Addition is " + result);
                break;

            case '-':
                result = firstNum - secondNum;
                System.out.println("the subtraction is " + result);
                break;

            case '/':
                if (firstNum == 0) {
                    System.out.println("you can not divide the number by 0");
                } else {
                    result = firstNum / secondNum;
                    System.out.println("The Division is " + result);
                }
                break;

            case '*':
                result = firstNum * secondNum;
                System.out.println("The Multiplicaiton is " + result);
                break;

            case '%':
                result = firstNum % secondNum;
                System.out.println("The Remainder is " + result);
                break;

            default:
                System.out.println("Enter a Operator + - * / %");
        }
    }
}
