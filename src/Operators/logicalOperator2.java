package Operators;

import java.util.Scanner;

public class logicalOperator2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a Username");
        String userName = sc.nextLine();
        System.out.println("Enter a password");
        int password = sc.nextInt();

        if(userName=="admin" && password==123){
            System.out.println("you can access");
        }
        else {
            System.out.println("you cannot access");
        }
    }
}
