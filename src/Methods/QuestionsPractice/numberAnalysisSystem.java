package Methods.QuestionsPractice;

import java.util.Scanner;

public class numberAnalysisSystem {

    Scanner sc = new Scanner(System.in);
    int number = sc.nextInt();
    static String isPositive(int number){
        if(number>=0){
            return "positive";
        }
        else if (number<0){
            return "Negative";
        }
        else{
            return "Zero";
        }
    }

    public static void main(String[] args) {


        isPositive(int number);
    }

}
