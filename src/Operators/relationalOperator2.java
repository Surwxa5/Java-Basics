package Operators;

import java.util.Scanner;

public class relationalOperator2 {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        System.out.println("Enter your age ");
        int age = sc.nextInt();
        if(age>18 || age ==18){
            System.out.println("age is greater than or equal to 18");
        }
        else{
            System.out.println("less than 18");
        }
    }
}
