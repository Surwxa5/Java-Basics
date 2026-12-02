package Arrays;

import java.util.Scanner;

public class averageMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int [] marks = new int[5];

        int total = 0;

        for (int i = 0;i<marks.length;i++){
            System.out.println("Enter a sutdent marks " + (i+1));
            marks[i]= sc.nextInt();
            total+= marks[i];
        }

        int average = total/5;
        System.out.println("The average marks is "+average);
    }
}
