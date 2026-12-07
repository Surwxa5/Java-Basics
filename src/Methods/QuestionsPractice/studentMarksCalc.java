
import java.util.Scanner;

public class studentMarksCalc {

    static Scanner sc = new Scanner(System.in);

    // 1. Get marks of five subjects
    public static int[] getMarks() {

        int[] marks = new int[5];

        for (int i = 0; i < marks.length; i++) {
            System.out.print("Enter marks of subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }

        return marks;
    }

    // 2. Calculate total marks
    public static int calculateTotal(int[] marks) {

        int total = 0;

        for (int i = 0; i < marks.length; i++) {
            total = total + marks[i];
        }

        return total;
    }

    // 3. Calculate average
    public static double calculateAverage(int total) {

        double average = total / 5.0;

        return average;
    }

    // 4. Get grade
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
