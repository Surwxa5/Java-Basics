package Loops;

public class forEach_1 {
    public static void main(String[] args) {
        //finding the t0tal and adding the number
        int totalMarks = 0;
        int[] marks = {45, 67, 89, 56, 78};
        for(int mark : marks){
            System.out.println(mark);
            totalMarks +=mark;
        }
        System.out.println("the total marks is :"+ totalMarks);

//        finding the average
        int average = 0;
        average = totalMarks/5;
        System.out.println("The average marks is :"+average);
    }
}
