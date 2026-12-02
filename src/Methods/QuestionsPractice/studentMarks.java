//Write a method that accepts a student's marks and returns whether the student has passed or failed. Use 40 as the pass mark.


package Methods.QuestionsPractice;

public class studentMarks {
    static String checkResult(int marks){

        if(marks>=40){
            return "pass";
        }
        else{
            return "fail";
        }

    }
    public static void main(String[] args) {
    int marks = 65;
    String result = checkResult(marks);
        System.out.println(result);
    }
}
