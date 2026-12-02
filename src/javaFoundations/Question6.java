package javaFoundations;

import java.util.Scanner;

public class Question6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a marks of english");
        int english = sc.nextInt();
        System.out.println("Enter a marks of math");
        int math = sc.nextInt();
        System.out.println("Enter a marks of science");
        int science = sc.nextInt();
        System.out.println("Enter a marks of computer");
        int computer = sc.nextInt();
        System.out.println("Enter a marks of social");
        int social = sc.nextInt();

        int totalMarksAverage =(english+math+science+computer+social)/5;
        System.out.println("The average of a five subject is "+totalMarksAverage);


    }
}
