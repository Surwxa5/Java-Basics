package Operators;

import java.util.Scanner;

public class logicalOperator1 {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        System.out.println("Enter your age ");
        int age = sc.nextInt();
        if(age>=18 && age<=35){
            System.out.println("Age is between the 18 and 35 ");
        }
        else {
            System.out.println("Age is not beween the 18 and 35");
        }
    }
}
