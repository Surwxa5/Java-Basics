package Arrays;

public class Problem2 {
    public static void main(String[] args) {
        int[] marks = {10,20,30,40,50};
        marks[1]= 100;

        for(int i=0;i<marks.length;i++){
            System.out.println(marks[i]);
        }
    }
}
