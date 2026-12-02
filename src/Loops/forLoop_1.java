//Finding the total consumption..

package Loops;

import java.util.Scanner;

public class forLoop_1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int houseHolds = 7;

        int count=0;

        double totalConsumption = 0;

        double unitConsumed = 0;


        System.out.println("Enter a unit Consumption ");

        for (int i = 1; i <= houseHolds; i++) {

            unitConsumed = Integer.parseInt(sc.nextLine());
            System.out.println("Household " + i + ":" + unitConsumed);
        }

        if(unitConsumed>100){
            count++;
            System.out.println("The houses consumed more unit"+count);
        }

        totalConsumption = unitConsumed * 15;
        System.out.println("Total consumption:" + totalConsumption);


        double averageConsumption = totalConsumption / 7;
        System.out.println("average Consumption is:" + averageConsumption);


    }
}
