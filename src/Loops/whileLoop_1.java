// Simple atm machine
package Loops;

import java.util.Scanner;

public class whileLoop_1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner((System.in));

        String correctPin = "2026";

        int i = 1;

        String pin = "";

        while (i <= 3) {
            System.out.println("Enter a correct pin");
            pin = sc.nextLine();

            if (pin.equals(correctPin)) {
                System.out.println("Account guranted");
                break;
            } else {
                System.out.println("wrong pin ");
            }
            i++;
        }

        if (!pin.equals(correctPin))
            System.out.println("Account temporeraly locked");

    }
}
