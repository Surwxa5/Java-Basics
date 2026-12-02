package javaFoundations;

import java.util.Scanner;

public class Question2 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name");
        String name = sc.nextLine();
        System.out.println("Enter your age");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter you city");
        String city = sc.nextLine();
        System.out.println("Enter you favourite language");
        String language = sc.nextLine();

        System.out.println("Name:"+name);
        System.out.println("Age:"+age);
        System.out.println("city:"+city);
        System.out.println("Favourite language"+language);


    }
}
