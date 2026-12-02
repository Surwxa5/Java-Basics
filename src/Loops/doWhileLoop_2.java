package Loops;

import java.util.Scanner;

public class doWhileLoop_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String choice = "";

        do{
            System.out.println("Enter a marks :");
            int marks = Integer.parseInt(sc.nextLine());
            if(marks<=0 && marks>=100){
                System.out.println("invalid marks");
            }
            else {
                if(marks>=70 && marks<=100){
                    System.out.println("Distinction");
                }
                else if (marks>=60 && marks<=69){
                    System.out.println("Credited");
                }
                else if (marks>=50 && marks<=59){
                    System.out.println("pass");
                }
                else {
                    System.out.println("fail");
                }
            }
            System.out.println("if you want to continue type yes otherwise type no ");
             choice = sc.nextLine();


        }while(choice.equalsIgnoreCase("yes") );
        System.out.println("Terminated");
    }
}
