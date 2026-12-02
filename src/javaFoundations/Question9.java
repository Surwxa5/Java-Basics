package javaFoundations;

import java.util.Scanner;

public class Question9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a customer name");
        String name = sc.nextLine();
        System.out.println("Previous meter reading");
        double previous = sc.nextInt();
        System.out.println("Current meter reading");
        double current = sc.nextInt();
        double unitConsumed = current - previous;
        double totalBill = unitConsumed*15;
        System.out.println("Customer Name:"+name);
        System.out.println("The total unit is " + unitConsumed);
        System.out.println("The total bill is " + totalBill);
    }
}
