package javaFoundations;

import java.util.Scanner;

public class Question8 {
    public static void main(String[] args) {
        final int totalSubject = 3;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name");
        String name = sc.nextLine();
        System.out.println("Enter a mathematics marks");
       double math = sc.nextInt();
        System.out.println("Enter a marks of english");
        double english = sc.nextInt();
        System.out.println("Enter a marks of computer");
        double computer = sc.nextInt();

        double totalMarks = math+english+computer;
        double average = totalMarks/totalSubject;
        int intAverage = (int) average;
        System.out.println("Student name:"+name);
        System.out.println("Total Marks "+totalMarks);
        System.out.println("converting the double into int " + intAverage);


    }
}
