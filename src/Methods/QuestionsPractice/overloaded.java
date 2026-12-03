package Methods.QuestionsPractice;

public class overloaded {
    static int multiply(int num1,int num2){
        return num1*num2;
    }
    static int multiply(int num1,int num2,int num3){
        return num1*num2*num3;
    }
    static double multiply(double num1,double num2){
        return num1*num2;
    }
    public static void main(String[] args) {
    System.out.println(multiply(10,20));
        System.out.println(multiply(10,20,30));
        System.out.println(multiply(10.5,20.3));


    }
}
