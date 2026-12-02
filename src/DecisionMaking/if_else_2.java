package DecisionMaking;

import java.util.Scanner;

public class if_else_2 {
    public static void main(String[] args) {
        double totalBill = 0;

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name");
        String name = sc.nextLine();

        System.out.println("Enter the bill consumed");
        double billConsumed = Double.parseDouble(sc.nextLine());

        System.out.println(name);

        if (billConsumed < 0) {
            System.out.println("invalid input");
        } else {
            if (billConsumed > 100) {
                totalBill = billConsumed * 5;
                System.out.println("Bill amount is :" + totalBill);

            } else if (billConsumed > 101 && billConsumed < 200) {
                totalBill = billConsumed * 7;
                System.out.println("Bill amount is :" + totalBill);
            } else {
                totalBill = billConsumed * 10;
                System.out.println("Bill amount is :" + totalBill);
            }
        }

        if (totalBill > 2000) {
            System.out.println("the total bill is :" + totalBill * (5 / 100));
        } else if (totalBill > 500) {
            System.out.println("Regular consumer");
        } else {
            System.out.println("Low consumption consumer");
        }

    }
}
