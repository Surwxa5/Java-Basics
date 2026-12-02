package javaFoundations;
import java.util.Scanner;
public class Quesation1 {
    public static void main(String args[]){
        int num1;
        int num2;
        int sum;
       double Division;
        int Difference;
        int Remainder;
        int Product;

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a first number");
        num1=sc.nextInt();
        System.out.println("Enter a second number");
        num2 = sc.nextInt();
        sum = num1+num2;
        System.out.print("Sum:\n"+sum);
        Difference = num1-num2;
        System.out.print("Difference:\n"+Difference);
        Division = num1 / num2;
        System.out.print("Division:\n"+Division);
        Product = num1*num2;
        System.out.print("Product:\n"+Product);
        Remainder = num1%num2;
        System.out.print("Remainder:\n"+Remainder);


    }
}
