package Methods.QuestionsPractice;

public class oddEven {
    static void checkEven(int num){
        if(num%2==0){
            System.out.println("The number is even");
        }
        else {
            System.out.println("The number is odd");
        }
    }
    public static void main(String[] args) {
        checkEven(12);
    }
}
