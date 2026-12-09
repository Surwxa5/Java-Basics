package Methods.QuestionsPractice;
import java.util.Scanner;

public class studentMarksCalc {

    static int[] getMarks(){
        Scanner sc = new Scanner(System.in);
        int [] marks = new int [5];
        for (int i = 0;i<marks.length;i++){
            marks [i]= sc.nextInt();
        }
        return marks;
    }
    static int calculateTotal(int[]marks){
        int total=0;
        for (int i =1;i<marks.length;i++){
           total += marks[i];
        }
        return total;
    }
    static double calculateAverage(int total){
       double average = total/5.0;

        return average;
    }
    public static String getGrade(double average) {

        if (average >= 80) {
            return "A";
        }
        else if (average >= 60) {
            return "B";
        }
        else if (average >= 40) {
            return "C";
        }
        else {
            return "Fail";
        }
    }

    // 5. Display result
    public static void displayResult(int total, double average, String grade) {

        System.out.println("\n----- Student Result -----");
        System.out.println("Total Marks: " + total);
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);
    }

    // 6. Main method
    public static void main(String[] args) {

        int[] marks = getMarks();

        int total = calculateTotal(marks);

        double average = calculateAverage(total);

        String grade = getGrade(average);

        displayResult(total, average, grade);
    }
}