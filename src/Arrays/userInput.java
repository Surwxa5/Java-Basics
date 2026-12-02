package Arrays;

import java.util.Scanner;

public class userInput {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int [] marks = new int[5];
       for(int i = 0;i<marks.length;i++){
           System.out.println("Enter a marks"+(i+1));
           marks[i] = sc.nextInt();
        }
       for(int mark : marks){
           System.out.print("marks " + mark);
       }
    }
}
