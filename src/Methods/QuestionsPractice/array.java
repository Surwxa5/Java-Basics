package Methods.QuestionsPractice;

public class array {
    static void evenNumber(int[] number){
        for(int i  =1;i<number.length;i++){
            if(i%2==0){
                System.out.println("Even number");
            }
            else {
                System.out.println("odd number");
            }
        }
    }

    public static void main(String[] args) {
        int[] number ={2,3,4,5,6,7,8};
    }
}
